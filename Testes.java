import javax.swing.SwingUtilities;
import javax.xml.validation.Validator;

//classe principal: so abre a janela do sistema
public class Testes {
    public static void main (String [] args){
        //o Swing pede que a janela seja criada na thread de interface
        // SwingUtilities.invokeLater(() -> new TelaEstoque().setVisible(true));


        // Validações
        try{
            Categoria categoria1 = new Categoria("Denis", null);
        }catch (Exception erro){
            System.out.println(erro.getMessage());
        }

        try{
            Estoque estoque1 = new Estoque("Pacote de Arroz!");
            System.out.println("Estoque adicionado!");
        }catch (Exception erro){
            System.out.println(erro.getMessage());
        }
        

        try{
            Item item1 = new Item("Pacote de Feijão", 20000, 20, -1, null);
        }catch(Exception erro){
            System.out.println("Algum valor está invalido!");
        }

        



        Estoque estoque = new Estoque("Estoque principal");
        Categoria categoria = new Categoria("Grãos", estoque);
        Item item = null;


        
        try {
            item = new Item("Pacote de Feijão", 9.90, 6.50, 20, categoria);
            categoria.adicionarItem(item);
            System.out.println("Obtido:   " + item.getNome() + " com " + item.getQuantidade() + " unidade(s)");
        } catch (IllegalArgumentException erro){
            System.out.println("Obtido:   erro inesperado - " + erro.getMessage());
        }

       
        try {
            new Item("", 9.90, 6.50, 20, categoria);
            System.out.println("Obtido:   FALHOU, o item sem nome foi aceito");
        } catch (IllegalArgumentException erro){
            System.out.println("Obtido:   " + erro.getMessage());
        }

        
        try {
            item.retirar(50);
            System.out.println("Obtido:   FALHOU, a retirada foi aceita");
        } catch (IllegalArgumentException erro){
            System.out.println("Obtido:   " + erro.getMessage());
            System.out.println("Estoque atual: " + item.getQuantidade());
                                    
        }
    }
}