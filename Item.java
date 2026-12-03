public class Item {
    private String nome;
    private double precoVenda;
    private double precoCompra;
    private int quantidade;

    public Item (String nome, double precoVenda, double precoCompra, int quantidade){
        this.nome = nome;
        this.precoVenda = precoVenda;
        this.precoCompra = precoCompra;
        this.quantidade=quantidade;
    }
    
    //setters
    public void setNome(String nome){
        if(nome != null && !nome.isBlank()){
            this.nome=nome;
        }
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

    //getters

    public String getNome(){
        return this.nome;
    }

    public double getPrecoVenda(){
        return this.precoVenda;
    }

    public double getPrecoCompra(){
        return this.precoCompra;
    }

    public int getQuantidade(){
        return this.quantidade;
    }
}
