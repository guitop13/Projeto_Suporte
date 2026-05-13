import dao.ClienteDAO;
import model.Cliente;


public class teste {
    public static void main(String[] args) {

        try {
            ClienteDAO dao =  new  ClienteDAO();

            Cliente c = new Cliente("Guilherme","111110000","hhhhh@gmail.com");
            

            dao.insert(c);
            
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
}

    }


}
