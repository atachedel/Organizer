//representa um produto, com nome, precos e quantidade
public class Item {
    private String nome;
    private double precoVenda;
    private double precoCompra;
    private int quantidade;
    private Categoria categoria;

    //cria o item com todos os dados
    //se algum dado for invalido, lanca IllegalArgumentException e o item nao e criado
    public Item (String nome, double precoVenda, double precoCompra, int quantidade, Categoria categoria){
        //Condição que impede item sem nome
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("O nome do item é obrigatório.");
        }
        //Condição que evita valores negativos
        if (precoVenda < 0){
            throw new IllegalArgumentException("O preço de venda não pode ser negativo.");
        }
        if (precoCompra < 0){
            throw new IllegalArgumentException("O preço de compra não pode ser negativo.");
        }
        if (quantidade < 0){
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }

        this.nome = nome.trim();
        this.precoVenda = precoVenda;
        this.precoCompra = precoCompra;
        this.quantidade = quantidade;
        this.categoria = categoria;
    }

    //operacoes de estoque

    //coloca mais unidades no estoque do item
    //so aceita quantidade maior que zero
    public void adicionar(int qtd){
        if (qtd <= 0){
            throw new IllegalArgumentException("A quantidade a adicionar deve ser maior que zero.");
        }
        this.quantidade += qtd;
    }

    //tira unidades do estoque do item
    //regra de negocio: nao deixa retirar mais do que tem em estoque
    public void retirar(int qtd){
        if (qtd <= 0){
            throw new IllegalArgumentException("A quantidade a retirar deve ser maior que zero.");
        }
        if (qtd > this.quantidade){
            throw new IllegalArgumentException("Estoque insuficiente: há apenas " + this.quantidade + " unidade(s) disponível(is).");
        }
        this.quantidade -= qtd;
    }
    
    //setters, hyago para de narrar minhas ações

    public void setNome(String nome){
        if(nome != null && !nome.isBlank()){
            this.nome=nome;
        }
    }

    public void setCategoria(Categoria categoria){
        this.categoria = categoria;
    }

    public void setPrecoVenda(double precoVenda){
        if(precoVenda > 0){
            this.precoVenda=precoVenda;
        }
    }

    public void setPrecoCompra(double precoCompra){
        if (precoCompra > 0){
            this.precoCompra=precoCompra;
        }
    }

    public void setQuantidade (int quantidade){
        if (quantidade >= 0){
            this.quantidade=quantidade;
        }
    }

    public double totalCompra(){
        return getPrecoCompra() * getQuantidade();
    }

    //getters

    //retorna o nome do item
    public String getNome(){
        return this.nome;
    }

    //retorna o preco de venda
    public double getPrecoVenda(){
        return this.precoVenda;
    }

    //retorna o preco de compra
    public double getPrecoCompra(){
        return this.precoCompra;
    }

    //retorna a quantidade do item
    public int getQuantidade(){
        return this.quantidade;
    }

    //retorna a categoria do item
    public Categoria getCategoria(){
        return this.categoria;
    }
}
