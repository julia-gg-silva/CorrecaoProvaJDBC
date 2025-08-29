package org.example.dao;

import org.example.model.Maquina;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MaquinaDAO {

    public void cadastrarMaquina(Maquina maquina) {
        String sql = "INSERT INTO Maquina( nome, setor, status) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, maquina.getNome());
            stmt.setString(2, maquina.getSetor());
            stmt.setString(3, maquina.getStatus());

            stmt.executeUpdate();

            System.out.println("\nMáquina cadastrada com sucesso!\n");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean maquinaJaExistente(String nome, String setor) {
        String sql = "SELECT id, nome, setor, status FROM Maquina WHERE nome = ? AND setor = ? ";
        boolean existe = false;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, setor);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                existe = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return existe;
    }

    public List<Maquina> listarMaquinasPorStatus(String status) {
        String sql = "SELECT id,nome,setor,status FROM Maquina WHERE status = ?";

        List<Maquina> maquinas = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String setor = rs.getString("setor");
                String newStatus = rs.getString("status");

                Maquina maquina = new Maquina(id, nome, setor, status);
                maquinas.add(maquina);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return maquinas;
    }

    public void atualizarStatusMaquina(int idMaquina, String status) {
        String sql = "UPDATE Maquina SET status = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);
            stmt.setInt(2, idMaquina);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
