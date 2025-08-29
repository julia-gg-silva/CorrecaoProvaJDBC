package org.example.dao;

import org.example.model.Maquina;
import org.example.model.Tecnico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TecnicoDAO {

    public void cadastrarTecnico(Tecnico tecnico){
        String sql = "INSERT INTO Tecnico( nome, especialidade) VALUES (?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tecnico.getNome());
            stmt.setString(2, tecnico.getEspecialidade());

            stmt.executeUpdate();

            System.out.println("\nTécnico cadastrado com sucesso!\n");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean tecnicoJaExistente(String nome){
        String sql = "SELECT id, nome, especialidade FROM Tecnico WHERE nome = ?";
        boolean existe = false;

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setString(1, nome);

            ResultSet rs = stmt.executeQuery();

            if(rs.next()){
                existe = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return  existe;
    }

    public List<Tecnico> listarTecnicos() {
        String sql = "SELECT id,nome,especialidade FROM Tecnico";

        List<Tecnico> tecnicos = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String especialidade = rs.getString("especialidade");

               Tecnico tecnico = new Tecnico(id, nome, especialidade);
               tecnicos.add(tecnico);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tecnicos;
    }
}
