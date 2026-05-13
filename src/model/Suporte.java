package model;


// class suporte com seus atributos
public class Suporte{
    private String nome;
    private String tipo;
    private String telefone;
    private boolean disponivel;
    private String email;

    //Contrutor para criação de objetos 
    public Suporte(String nome, String tipo, String telefone, boolean disponivel, String email){
        this.nome = nome;
        this.tipo = tipo;
        this.telefone = telefone;
        this.disponivel = disponivel;
        this.email = email;
    }

    //metodo get para visualização de dados 
    public String getNome(){
        return nome;
    }
    public String getTipo(){
        return tipo;
    }
    public String getTelefone(){
        return telefone;
    }
    public boolean istDisponivel(){
        return disponivel;
    }
    public String getEmail(){
        return email;
    }

    //metodo set para manipulação dos dados
    public void setNome(String nome){
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
    }
    public void setTipo(String tipo){
        if (tipo != null && !tipo.isEmpty()) {
            this.tipo = tipo;
        }
    }
    public void setTelefone(String telefone){
        if (telefone != null && !telefone.isEmpty()) {
            this.telefone = telefone;
        }
    }
    public void setDisponivel(boolean disponivel){
        this.disponivel = disponivel;
    }
    public void setEmail(String email){
        if (email != null && !email.isEmpty()) {
            this.email = email;
        }
    }

    
}