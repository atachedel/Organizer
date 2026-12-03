import java.util.ArrayList;
import java.util.List;
public class Categoria {
    
    private String nome;
    private List<Item> items;

    public Categoria(String nome){

        this.nome = nome;
        this.items = new ArrayList<>();
    }
    public String getNome(){
        return nome;
    }
     public void adicionarItem(Item item) {
        items.add(item);
    }
      public List<Item> getItems() {
        return items;
    }
}