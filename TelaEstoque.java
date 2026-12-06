import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

//janela do sistema: so cuida de ler os campos e mostrar mensagens
//as regras de negocio ficam nas classes Item e Estoque, a tela apenas chama os metodos delas
public class TelaEstoque extends JFrame {
    private Estoque estoque; //guarda as categorias criadas
    private Item item; //item cadastrado no momento (null ate cadastrar)

    //campos de entrada
    private JTextField txtNome;
    private JTextField txtCategoria;
    private JTextField txtPrecoCompra;
    private JTextField txtPrecoVenda;
    private JTextField txtQuantidade;

    //botoes de acao
    private JButton btnCadastrar;
    private JButton btnConsultar;
    private JButton btnAdicionar;
    private JButton btnRetirar;

    //mostra o estado atual do item na parte de baixo da janela
    private JLabel lblStatus;

    //cria a janela, monta os componentes e liga os botoes aos metodos
    public TelaEstoque(){
        super("Organizer - Controle de Estoque");
        this.estoque = new Estoque("Estoque principal");

        montarTela();
        ligarEventos();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null); //abre no centro da tela
    }

    // Montagem da tela

    //cria os campos, os botoes e a linha de status
    private void montarTela(){
        //campos com seus rotulos, um embaixo do outro
        JPanel painelCampos = new JPanel(new GridLayout(5, 2, 8, 8));
        txtNome = new JTextField(15);
        txtCategoria = new JTextField(15);
        txtPrecoCompra = new JTextField(15);
        txtPrecoVenda = new JTextField(15);
        txtQuantidade = new JTextField(15);

        painelCampos.add(new JLabel("Nome:"));
        painelCampos.add(txtNome);
        painelCampos.add(new JLabel("Categoria:"));
        painelCampos.add(txtCategoria);
        painelCampos.add(new JLabel("Preço de compra (R$):"));
        painelCampos.add(txtPrecoCompra);
        painelCampos.add(new JLabel("Preço de venda (R$):"));
        painelCampos.add(txtPrecoVenda);
        painelCampos.add(new JLabel("Quantidade:"));
        painelCampos.add(txtQuantidade);

        //botoes lado a lado
        JPanel painelBotoes = new JPanel(new GridLayout(1, 4, 8, 8));
        btnCadastrar = new JButton("Cadastrar");
        btnConsultar = new JButton("Consultar");
        btnAdicionar = new JButton("Adicionar");
        btnRetirar = new JButton("Retirar");
        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnConsultar);
        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnRetirar);

        lblStatus = new JLabel();
        atualizarStatus();

        //junta tudo na janela, com uma margem em volta
        JPanel painelPrincipal = new JPanel(new BorderLayout(10, 10));
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        painelPrincipal.add(painelCampos, BorderLayout.NORTH);
        painelPrincipal.add(painelBotoes, BorderLayout.CENTER);
        painelPrincipal.add(lblStatus, BorderLayout.SOUTH);
        setContentPane(painelPrincipal);
    }

    //liga cada botao ao metodo que executa a acao
    private void ligarEventos(){
        btnCadastrar.addActionListener(e -> cadastrar());
        btnConsultar.addActionListener(e -> consultar());
        btnAdicionar.addActionListener(e -> adicionar());
        btnRetirar.addActionListener(e -> retirar());
    }

    // Ações dos botões

    //le os campos e cria o item; os erros de validacao viram mensagem na tela
    private void cadastrar(){
        try {
            String nome = lerTexto(txtNome, "Nome");
            String nomeCategoria = lerTexto(txtCategoria, "Categoria");
            double precoCompra = lerDecimal(txtPrecoCompra, "Preço de compra");
            double precoVenda = lerDecimal(txtPrecoVenda, "Preço de venda");
            int quantidade = lerInteiro(txtQuantidade, "Quantidade");

            //o construtor do Item confere as regras (nome, precos e quantidade)
            Item novo = new Item(nome, precoVenda, precoCompra, quantidade, null);

            //so depois do item ser valido a categoria e buscada ou criada no estoque,
            //assim nao sobra categoria vazia quando o cadastro da erro
            Categoria categoria = estoque.buscarOuCriarCategoria(nomeCategoria);
            novo.setCategoria(categoria);
            categoria.adicionarItem(novo);
            item = novo;

            atualizarStatus();
            mostrarInfo("Item \"" + item.getNome() + "\" cadastrado na categoria \"" + categoria.getNome() + "\"!");
        } catch (IllegalArgumentException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    //mostra todos os dados do item cadastrado
    private void consultar(){
        if (!temItem()){
            return;
        }
        String dados = "Nome: " + item.getNome()
                + "\nCategoria: " + item.getCategoria().getNome()
                + " (" + item.getCategoria().getItems().size() + " item(s) nessa categoria)"
                + "\nPreço de compra: " + formatarDinheiro(item.getPrecoCompra())
                + "\nPreço de venda: " + formatarDinheiro(item.getPrecoVenda())
                + "\nQuantidade em estoque: " + item.getQuantidade()
                + "\nTotal investido (compra x quantidade): " + formatarDinheiro(item.totalCompra());
        JOptionPane.showMessageDialog(this, dados, "Consulta do item", JOptionPane.INFORMATION_MESSAGE);
    }

    //pergunta quantas unidades entram e chama item.adicionar
    private void adicionar(){
        if (!temItem()){
            return;
        }
        try {
            Integer qtd = pedirQuantidade("Quantas unidades deseja adicionar?");
            if (qtd == null){
                return; //usuario cancelou
            }
            item.adicionar(qtd);
            atualizarStatus();
            mostrarInfo(qtd + " unidade(s) adicionada(s). Estoque atual: " + item.getQuantidade());
        } catch (IllegalArgumentException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    //pergunta quantas unidades saem e chama item.retirar (que barra estoque insuficiente)
    private void retirar(){
        if (!temItem()){
            return;
        }
        try {
            Integer qtd = pedirQuantidade("Quantas unidades deseja retirar?");
            if (qtd == null){
                return; //usuario cancelou
            }
            item.retirar(qtd);
            atualizarStatus();
            mostrarInfo(qtd + " unidade(s) retirada(s). Estoque atual: " + item.getQuantidade());
        } catch (IllegalArgumentException ex) {
            mostrarErro(ex.getMessage());
        }
    }

    // Leitura e validação dos campos

    //retorna o texto do campo; se estiver vazio, avisa qual campo falta
    private String lerTexto(JTextField campo, String nomeCampo){
        String texto = campo.getText().trim();
        if (texto.isEmpty()){
            campo.requestFocus();
            throw new IllegalArgumentException("O campo \"" + nomeCampo + "\" é obrigatório.");
        }
        return texto;
    }

    //converte o campo para numero com casas decimais (aceita virgula ou ponto)
    private double lerDecimal(JTextField campo, String nomeCampo){
        String texto = lerTexto(campo, nomeCampo).replace(",", ".");
        double valor;
        try {
            valor = Double.parseDouble(texto);
        } catch (NumberFormatException ex) {
            valor = Double.NaN;
        }
        //recusa texto que nao e numero e tambem "NaN"/"Infinity", que o Java aceitaria
        if (!Double.isFinite(valor)){
            campo.requestFocus();
            throw new IllegalArgumentException("O campo \"" + nomeCampo + "\" deve ser um número válido (ex: 19,90).");
        }
        return valor;
    }

    //converte o campo para numero inteiro
    private int lerInteiro(JTextField campo, String nomeCampo){
        String texto = lerTexto(campo, nomeCampo);
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            campo.requestFocus();
            throw new IllegalArgumentException("O campo \"" + nomeCampo + "\" deve ser um número inteiro (ex: 10).");
        }
    }

    //abre uma caixinha pedindo a quantidade; retorna null se o usuario cancelar
    private Integer pedirQuantidade(String pergunta){
        String resposta = JOptionPane.showInputDialog(this, pergunta, "Quantidade", JOptionPane.QUESTION_MESSAGE);
        if (resposta == null){
            return null;
        }
        if (resposta.isBlank()){
            throw new IllegalArgumentException("Informe uma quantidade.");
        }
        try {
            return Integer.parseInt(resposta.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("A quantidade deve ser um número inteiro (ex: 5).");
        }
    }

    // Auxiliares

    //confere se ja existe item cadastrado; se nao, avisa o usuario
    private boolean temItem(){
        if (item == null){
            mostrarErro("Nenhum item cadastrado ainda. Preencha os campos e clique em \"Cadastrar\".");
            return false;
        }
        return true;
    }

    //atualiza a linha de status com o item atual
    private void atualizarStatus(){
        if (item == null){
            lblStatus.setText("Nenhum item cadastrado.");
        } else {
            lblStatus.setText("Item atual: " + item.getNome() + " (" + item.getCategoria().getNome() + ")  |  Em estoque: " + item.getQuantidade());
        }
    }

    //formata um valor como dinheiro, ex: R$ 19,90
    private String formatarDinheiro(double valor){
        return String.format(Locale.forLanguageTag("pt-BR"), "R$ %.2f", valor);
    }

    //mensagem de sucesso
    private void mostrarInfo(String mensagem){
        JOptionPane.showMessageDialog(this, mensagem, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    //mensagem de erro/aviso
    private void mostrarErro(String mensagem){
        JOptionPane.showMessageDialog(this, mensagem, "Atenção", JOptionPane.WARNING_MESSAGE);
    }
}
