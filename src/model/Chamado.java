package model; 

public class Chamado {
    private int id;
    private Cliente cliente;
    private Suporte suporte;
    private String problema;
    private String localizacao;
    private Status status;

    public Chamado(Cliente cliente, Suporte suporte, String problema, String localizacao, Status status){
        this.cliente = cliente;
        this.suporte = suporte;
        this.problema = problema;
        this.localizacao = localizacao;
        this.status = status;
    }
    public int getId(){
        return id;
    }
    public Cliente getCliente(){
        return cliente;
    }
    public Suporte getSuporte(){
        return suporte;
    }
    public String getProblema(){
        return problema;
    }
    public String getLocalizacao(){
        return localizacao;
    }
    public Status getStatus(){
        return status;
    }

    public void setId(int id){
        this.id = id;
    }
    public void setCliente(Cliente cliente){
        this.cliente = cliente;
    }
    public void setSuporte(Suporte suporte){
        this.suporte = suporte;
    }
    public void setProblema(String problema){
        this.problema = problema;
    }
    public void setLocalizacao(String localizacao){
        this.localizacao = localizacao;
    }
    public void setStatus(Status status){
        this.status = status;
    }
}
