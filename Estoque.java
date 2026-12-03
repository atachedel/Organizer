public class Estoque {
    private int quantidade;
    private Categoria categoria;
    private boolean disponibilidade;

    public Estoque (int quantidade, Categoria categoria, boolean disponibilidade){
        if (this.quantidade >= 0){
            quantidade = this.quantidade;
        }
        disponibilidade = this.disponibilidade;
    }

    public int getQuantidade(){
        return this.quantidade;
    }

    public boolean getDisponibilidade(){
        return this.disponibilidade;
    }
    
    public void setQuantidade(){
        quantidade = this.quantidade;
    }

    public void setDisponibilidade(){
        disponibilidade = this.disponibilidade;
    }
}
