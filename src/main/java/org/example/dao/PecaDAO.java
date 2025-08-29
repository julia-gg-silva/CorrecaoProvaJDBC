package org.example.dao;

import org.example.model.Maquina;
import org.example.model.OrdemManutencao;
import org.example.model.Peca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PecaDAO {

    public void cadastrarPeca(Peca peca) {
        String sql = "INSERT INTO Peca( nome, estoque) VALUES (?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, peca.getNome());
            stmt.setDouble(2, peca.getEstoque());

            stmt.executeUpdate();

            System.out.println("\nPeça cadastrada com sucesso!\n");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean pecaJaExistente(String nome) {
        String sql = "SELECT id, nome, estoque FROM Peca WHERE nome = ?";
        boolean existe = false;

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nome);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                existe = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return existe;
    }

    public List<Peca> listarPeca() {

        String sql = "SELECT id,nome,estoque FROM Peca";

        List<Peca> pecas = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                double estoque = rs.getDouble("estoque");

                Peca peca = new Peca(id, nome, estoque);
                pecas.add(peca);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return pecas;
    }

}

