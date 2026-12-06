import java.util.ArrayList;
import java.util.List;

//guarda a quantidade, a categoria e se o produto ta disponivel
public class Estoque {
    private Categoria categoria;
    private String nome;
    private List<Categoria> categorias; //todas as categorias criadas no estoque
    //cria o estoque, so aceita quantidade se nao for negativa
    public Estoque(String nome){
        this.nome = nome;
        this.categorias = new ArrayList<>();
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

    //retorna todas as categorias do estoque
    public List<Categoria> getCategorias(){
        return this.categorias;
    }

    // Categorias

    //procura a categoria pelo nome (sem diferenciar maiuscula e minuscula)
    //se ainda nao existir, cria uma nova e guarda na lista
    public Categoria buscarOuCriarCategoria(String nomeCategoria){
        if (nomeCategoria == null || nomeCategoria.isBlank()){
            throw new IllegalArgumentException("O nome da categoria é obrigatório.");
        }
        String nomeLimpo = nomeCategoria.trim();
        for (Categoria c : categorias){
            if (c.getNome().equalsIgnoreCase(nomeLimpo)){
                return c;
            }
        }
        Categoria nova = new Categoria(nomeLimpo, this);
        categorias.add(nova);
        return nova;
    }
}
