import java.util.ArrayList;
import java.util.List;

//agrupa os itens por categoria (ex: bebidas, limpeza)
public class Categoria {
    private Estoque estoque;
    private String nome;
    private List<Item> items;

    //cria a categoria com o nome e uma lista de itens vazia
    public Categoria(String nome, Estoque estoque){
    if (nome == null || nome.isBlank()){
        throw new IllegalArgumentException("Nome da categoria inválido!");
    }
    if (estoque == null){
        throw new IllegalArgumentException("Estoque inválido!");
    }
    this.nome = nome.trim();
    this.estoque = estoque;
    this.items = new ArrayList<>();
}

public String getNome(){
    return nome;
}

    //coloca um item novo na categoria
    public void adicionarItem(Item item) {
        items.add(item);
    }

    //retorna todos os itens da categoria
    public List<Item> getItems() {
        return items;
    }
    //TESTE
    public void mostrarCompras(){
             for (Item item : items){
        System.out.println(item.getNome() + " - " + item.getPrecoCompra() + " x " + item.getQuantidade() + " = " + item.totalCompra());

     }
    }
    public void somarCompra(){
    double totalCompra = 0;

     
     for (Item item : items) {
        totalCompra += item.getPrecoCompra() * item.getQuantidade();

    }
        System.out.println("Total de compra: " + totalCompra);
    }
    public void somarVenda(){
    double totalVenda = 0;

     for (Item item : items) {
        totalVenda += item.getPrecoVenda() * item.getQuantidade();
    }
       System.out.println("Total de venda: " + totalVenda);
    }

public void somartotal() {
mostrarCompras();
somarCompra();
somarVenda();
}
}