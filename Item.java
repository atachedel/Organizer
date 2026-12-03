public class Item {
    private String nome;
    private double precoVenda;
    private double precoCompra;

    public Item (String nome, double precoVenda, double precoCompra){
        this.nome = nome;
        this.precoVenda = precoVenda;
        this.precoCompra = precoCompra;
    }
    
    //setters
    public void setNome(String nome){
        if(nome != null && !nome.isBlank()){
            this.nome=nome;
        }
    }
    
    public void setPrecoVenda(double precoVenda){
        if(precoVenda != 0){
            this.precoVenda=precoVenda;
        }
    }

    public void setPrecoCompra(double precoCompra){
        if (precoCompra != 0){
            this.precoCompra=precoCompra;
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
}
