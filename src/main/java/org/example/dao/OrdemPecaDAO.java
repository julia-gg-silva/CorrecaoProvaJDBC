package org.example.dao;

import org.example.model.OrdemManutencao;
import org.example.model.OrdemPeca;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class OrdemPecaDAO {

    public void associarPecaAOrdem(OrdemPeca ordemPeca) {
        String sql = "INSERT INTO OrdemPeca( idOrdem, idPeca, quantidade) VALUES (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, ordemPeca.getIdOrdem());
            stmt.setInt(2, ordemPeca.getIdPeca());
            stmt.setDouble(3, ordemPeca.getQuantidade());

            stmt.executeUpdate();

            System.out.println("\nPeça associada à Ordem de Manutenção com sucesso!\n");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
