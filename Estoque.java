//guarda a quantidade, a categoria e se o produto ta disponivel
public class Estoque {
    private Categoria categoria;
    private String nome;
    //cria o estoque, so aceita quantidade se nao for negativa
    public Estoque(String nome){
        setNome(nome);
    }

    //setters
    //muda a categoria, ignora null
    public void setCategoria(Categoria categoria){
        if (categoria == null){
            throw new IllegalArgumentException("Categoria Invalida!");
            }
        this.categoria = categoria;
}

    public void setNome(String nome){
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Nome invalido");
        }
        this.nome = nome.trim();
}
    //getters
    public String getNome(){
        return nome;
    }

    //retorna a categoria do estoque
    public Categoria getCategoria(){
        return this.categoria;
    }
}
