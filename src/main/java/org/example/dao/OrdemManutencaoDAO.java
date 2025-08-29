package org.example.dao;

import org.example.model.Maquina;
import org.example.model.OrdemManutencao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class OrdemManutencaoDAO {

    public void cadastrarOrdemManutencao(OrdemManutencao ordemManutencao) {
        String sql = "INSERT INTO OrdemManutencao( idMaquina, idTecnico, dataSolicitacao, status) VALUES (?,?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ordemManutencao.getIdMaquina());
            stmt.setInt(2, ordemManutencao.getIdTecnico());
            stmt.setDate(3, Date.valueOf(ordemManutencao.getDataSolicitacao()));
            stmt.setString(4, ordemManutencao.getStatus());

            stmt.executeUpdate();

            System.out.println("\nOrdem de Manutenção solicitada com sucesso!\n");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<OrdemManutencao> listarOrdemManutencao(String status) {
        String sql = "SELECT id,idMaquina,idTecnico,dataSolicitacao,status FROM OrdemManutencao WHERE status = ?";

        List<OrdemManutencao> ordens = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, status);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                int idMaquina = rs.getInt("idMaquina");
                int idTecnico = rs.getInt("idTecnico");
                LocalDate dataSolicitacao =rs.getDate("dataSolicitacao").toLocalDate();
                String newStatus = rs.getString("status");

                OrdemManutencao ordemManutencao = new OrdemManutencao(id, idMaquina, idTecnico, dataSolicitacao, newStatus);
                ordens.add(ordemManutencao);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return ordens;
    }
}
