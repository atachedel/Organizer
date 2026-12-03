public class Usuario{
    public int id;
    private String nome;
    private String email;
    private String senha;

    public Usuario(int id, String nome, String email, String senha){
        this.id = id;
        this.nome = nome;
        this.senha = senha;
    }

    //setters
    public void setId (int id){
        this.id = id;
    }
    
    public void setNome (String nome){
        this.nome = nome;
    }

    public void setEmail (String email){
        this.email = email;
    }

    public void setSenha (String senha){
        this.senha = senha;
    }

    //getters
    public int getId() {
        return this.id;
    }

    public String getNome(){
        return this.nome;
    }

    public String getEmail(){
        return this.email;
    }
    //não vai ter getSenha, por razões óbvias
}