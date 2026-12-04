import java.util.ArrayList;
import java.util.List;

//agrupa os itens por categoria (ex: bebidas, limpeza)
public class Categoria {
    
    private String nome;
    private List<Item> items;

    //cria a categoria com o nome e uma lista de itens vazia
    public Categoria(String nome){

        this.nome = nome;
        this.items = new ArrayList<>();
    }

    //retorna o nome da categoria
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
    public void lerItens() {
        for (Item item : items) {
            System.out.println(item.getNome());
        }
    }
}
