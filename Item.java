//representa um produto, com nome, precos e quantidade
public class Item {
    private String nome;
    private double precoVenda;
    private double precoCompra;
    private int quantidade;
    private Categoria categoria;

    //cria o item com todos os dados
    public Item (String nome, double precoVenda, double precoCompra, int quantidade, Categoria categoria){
        this.nome = nome;
        
        //Condição que evita valores negativos
        if( precoVenda >= 0){
        this.precoVenda = precoVenda;
        }
        else{
            System.out.println("Total invalido");
        }
        if( precoCompra >= 0){
        this.precoCompra = precoCompra;
        }
        else{
        System.out.println("Total invalido");
        }

        this.quantidade=quantidade;
        this.categoria = categoria;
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
}
