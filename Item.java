//representa um produto, com nome, precos e quantidade
public class Item {
    private String nome;
    private double precoVenda;
    private double precoCompra;
    private int quantidade;

    //cria o item com todos os dados
    public Item (String nome, double precoVenda, double precoCompra, int quantidade){
        this.nome = nome;
        this.precoVenda = precoVenda;
        this.precoCompra = precoCompra;
        this.quantidade=quantidade;
    }
    
    //setters

    //muda o nome, ignora nome vazio
    public void setNome(String nome){
        if(nome != null && !nome.isBlank()){
            this.nome=nome;
        }
    }
    
    //muda o preco de venda, so aceita maior que zero
    public void setPrecoVenda(double precoVenda){
        if(precoVenda > 0){
            this.precoVenda=precoVenda;
        }
    }

    //muda o preco de compra, so aceita maior que zero
    public void setPrecoCompra(double precoCompra){
        if (precoCompra > 0){
            this.precoCompra=precoCompra;
        }
    }

    //muda a quantidade, ignora valor negativo
    public void setQuantidade (int quantidade){
        if (quantidade >= 0){
            this.quantidade=quantidade;
        }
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
