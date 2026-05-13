package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Suporte;
import model.Cliente;
import model.Conexao;

public class SuporteDAO {
    public void insert(Suporte suporte){
        String sql = "INSERT INTO suporte(nome, setor, email) VALUES (?,?,?)";
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, suporte.getNome());
            ps.setString(2,suporte.getTipo());
            ps.setString(3,suporte.getEmail());

            ps.executeUpdate();
            System.out.println("valor inserido com sucesso");

            ps.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void listar(Suporte suporte){
        String sql ="SELECT * FROM suporte";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String nome = rs.getString(suporte.getNome());
                String tipo = rs.getString(suporte.getTipo());
                String email = rs.getString(suporte.getEmail());

                System.out.println(nome +" - " + tipo +" - " + email);
            }
            rs.close();
            ps.close();
            conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
     public void update(Cliente cliente){
        String sql = "UPDATE suporte SET nome = ? WHERE nome = ?";
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, cliente.getNome());

            ps.executeUpdate();

            System.out.println("Dados atualizados");

            conn.close();
            ps.close();;
        } catch (Exception e) {
        }
     }
     public void deletar (){
        String sql = "DELETE FROM suporte WHERE id = ?";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);



        } catch (Exception e) {
        }
     }
   
}

