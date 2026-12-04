//guarda a quantidade, a categoria e se o produto ta disponivel
public class Estoque {
    private int quantidade;
    private Categoria categoria;
    private boolean disponibilidade;
    private Item item;
    //cria o estoque, so aceita quantidade se nao for negativa
    public Estoque(int quantidade, Categoria categoria, boolean disponibilidade){
        this.categoria = categoria;
        this.disponibilidade = disponibilidade;
        if (quantidade >= 0){
            this.quantidade = quantidade;
        }
    }

    //setters

    //muda a quantidade, ignora valor negativo
    public void setQuantidade(int quantidade){
        if (quantidade >= 0){
            this.quantidade = quantidade;
        }
    }

    //muda a categoria, ignora null
    public void setCategoria(Categoria categoria){
        if (categoria != null){
            this.categoria = categoria;
        }
    }

    //marca se ta disponivel ou nao
    public void setDisponibilidade(boolean disponibilidade){
        this.disponibilidade = disponibilidade;
    }

    //getters

    //retorna a quantidade atual
    public int getQuantidade(){
        return this.quantidade;
    }

    //retorna a categoria do estoque
    public Categoria getCategoria(){
        return this.categoria;
    }

    //retorna se ta disponivel
    public boolean getDisponibilidade(){
        return this.disponibilidade;
    }
    public double somaPrecocompra(){
        return this.item.getPrecoCompra() * getQuantidade(); 
    }
    public double somaPrecovenda(){
        return this.item.getPrecoVenda() * getQuantidade();
    }
}
