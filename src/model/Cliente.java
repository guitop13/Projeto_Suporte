package model;

//  Criando minha classe Cliente 
public class Cliente{ 
    private int id;
    private String nome;  
    private String telefone;
    private String email;

    // meu metodo contrutor para poder criar os objetos
    public Cliente(String nome, String telefone, String email){         
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }
    // metodos get para poder selecionar e mostrar os dados do meu cliente
    public String getNome(){ 
        return nome;
    }
    public String getTelefone(){
        return telefone;
    }
    public String getEmail(){
        return email;
    }
    public int getId(){
        return id;
    }

    // metodos setter para manipular os dados de acordo com o que for permitido 
    public void setNome(String nome){
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }else{
            System.out.println("Nao é possivel nome vazio/null");
        }
    }

    public void setTelefone(String telefone){
        this.telefone = telefone;
    }

    public void setEmail(String email){
        if (email !=null && !nome.isEmpty()) {
            this.email = email;
        }else{
            System.out.println("Não é possivel email vazio/null");
        }
    }
    public void setId(int id){
        this.id = id;

    }

}
