package org.example;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ContatoDAO {


    public static void inserirContato(Contato contato) {
        String sql = "INSERT INTO contato (nome, telefone) VALUES (?, ?)";


        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {


            stmt.setString(1, contato.getNome());
            stmt.setString(2, contato.getTelefone());
            stmt.executeUpdate();


            System.out.println("Contato inserido com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static void atualizarContato(int id, String novoNome, String novoTelefone) {
        String sql = "UPDATE contato SET nome = ?, telefone = ? WHERE id = ?";


        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {


            stmt.setString(1, novoNome);
            stmt.setString(2, novoTelefone);
            stmt.setInt(3, id);
            stmt.executeUpdate();


            System.out.println("Contato atualizado com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static List<Contato> listarTodos() {
        String sql = "SELECT id, nome, telefone FROM contato ORDER BY nome ASC";
        List<Contato> contatos = new ArrayList<>();
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {


            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String telefone = rs.getString("telefone");


                Contato ctt = new Contato(id, nome, telefone);
                contatos.add(ctt);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return contatos;
    }


    public static void deletarContato(int id) {
        String sql = "DELETE FROM contato WHERE id = ?";


        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {


            stmt.setInt(1, id);
            stmt.executeUpdate();


            System.out.println("Contato deletado com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static List<Contato> pesquisarPorNome(String nomeParcial) {
        String sql = "SELECT id, nome, telefone FROM contato WHERE nome LIKE ? ORDER BY nome ASC";
        List<Contato> contatos = new ArrayList<>();


        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {


            stmt.setString(1, "%" + nomeParcial + "%");
            ResultSet rs = stmt.executeQuery();


            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String telefone = rs.getString("telefone");
                contatos.add(new Contato(id, nome, telefone));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }


        return contatos;
    }
}
