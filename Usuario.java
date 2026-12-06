//guarda os dados de quem usa o sistema
public class Usuario{
    private String nome;
    private String email;
    private String senha;

    //cria o usuario com nome, email e senha
    public Usuario(String nome, String email, String senha){
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    //setters

    //muda o nome do usuario
    public void setNome (String nome){
        this.nome = nome;
    }

    //muda o email do usuario
    public void setEmail (String email){
        this.email = email;
    }

    //muda a senha do usuario
    public void setSenha (String senha){
        this.senha = senha;
    }
    //getters

    //retorna o nome do usuario
    public String getNome(){
        if (this.nome == null || this.nome.isBlank()){
            throw new IllegalArgumentException("Nome de Usuário inválido!");
        }
        return this.nome;
    }

    //retorna o email do usuario
    public String getEmail(){
        if (this.email == null || this.email.isBlank()){
            throw new IllegalArgumentException("Email inválido!");
        }
        return this.email;
    }

    // Criações

    //necessita de banco de dados -não utilizada no momento
    public Categoria criarCategoria(String nome, Estoque estoque){
        Categoria categoria = new Categoria(nome, estoque);
        return categoria;
    }

    public Item criarItem(String nome, double vendaPreco, double compraPreco, int quantidade, Categoria categoria){
        Item coisa = new Item(nome, vendaPreco, compraPreco, quantidade, categoria);
        categoria.adicionarItem(coisa);
        return coisa;
    }
    //não vai ter getSenha, por razões óbvias
}
