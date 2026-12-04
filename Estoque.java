//guarda a quantidade, a categoria e se o produto ta disponivel
public class Estoque {
    private Categoria categoria;
    private Item item;
    private String nome;
    //cria o estoque, so aceita quantidade se nao for negativa
    public Estoque(String nome){
        this.nome = nome;
    }

    //setters
    //muda a categoria, ignora null
    public void setCategoria(Categoria categoria){
        if (categoria != null){
            this.categoria = categoria;
        }
    }

    public void setNome(String nome){
        this.nome = nome;
    }
    //getters
    public String getNome(){
        return nome;
    }

    //retorna a categoria do estoque
    public Categoria getCategoria(){
        return this.categoria;
    }

    public double somaPrecocompra(){
        return this.item.getPrecoCompra() * item.getQuantidade(); 
    }
    public double somaPrecovenda(){
        return this.item.getPrecoVenda() * item.getQuantidade();
    }
}
