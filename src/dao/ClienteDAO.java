package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Cliente;
import model.Conexao;

public class ClienteDAO {
    public void insert( Cliente cliente){
        String sql = "INSERT INTO cliente (nome, telefone, email) VALUES (?,?,?)";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,cliente.getNome());
            ps.setString(2,cliente.getTelefone());
            ps.setString(3,cliente.getEmail());

            ps.executeUpdate();

            System.out.println("Inserido com sucesso ");

            ps.close();
            conn.close();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void listar(){
        String sql = "SELECT * FROM cliente";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String nome = rs.getString("nome");
                String telefone = rs.getString("telefone");
                String email = rs.getString("email");

                System.out.println(nome + " - " + telefone + " - " + email);

            }
            rs.close();
            ps.close();
            conn.close();
            

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    public void atualizar(Cliente cliente){
        String sql = "UPDATE cliente SET nome = ?, telefone = ?, email = ? where  id = ? ";

        try {
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1,cliente.getNome());
            ps.setString(2,cliente.getTelefone());
            ps.setString(3,cliente.getEmail());
            ps.setInt(4,cliente.getId());

            ps.executeUpdate();

            System.out.println("Dados Atualizados");

            ps.close();
            conn.close();
            

        } catch (Exception e ) {
            e.printStackTrace();
        }
    }
    public void deletar(Cliente cliente){
        String sql = "DELETE FROM cliente WHERE id = ? ";
        try {
            Connection conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1,cliente.getId());

            ps.executeUpdate();
            System.out.println("Dados deletado");

            ps.close();
            conn.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
