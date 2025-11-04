package dao;

import model.Atributo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtributoDAO {
    private Connection conn;

    // Construtor: conecta ao banco
    public AtributoDAO() throws Exception {
        conn = ConexaoMySQL.conectar();
    }


    // Cria atributos para um personagem
    public void criar(Atributo a) throws SQLException {
        String sql = "INSERT INTO atributo(personagem_id, forca, destreza, inteligencia, constituicao, carisma) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getPersonagemId());
            ps.setInt(2, a.getForca());
            ps.setInt(3, a.getDestreza());
            ps.setInt(4, a.getInteligencia());
            ps.setInt(5, a.getConstituicao());
            ps.setInt(6, a.getCarisma());
            ps.executeUpdate();
        }
    }

    // Atualiza os atributos de um personagem
    public void atualizar(Atributo a) throws SQLException {
        String sql = "UPDATE atributo SET forca=?, destreza=?, inteligencia=?, constituicao=?, carisma=? WHERE personagem_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getForca());
            ps.setInt(2, a.getDestreza());
            ps.setInt(3, a.getInteligencia());
            ps.setInt(4, a.getConstituicao());
            ps.setInt(5, a.getCarisma());
            ps.setInt(6, a.getPersonagemId());
            ps.executeUpdate();
        }
    }

    // Lista os atributos de um personagem pelo ID
    public List<Atributo> listarPorPersonagem(int personagemId) throws SQLException {
        List<Atributo> lista = new ArrayList<>();
        String sql = "SELECT * FROM atributo WHERE personagem_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, personagemId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Atributo(
                            rs.getInt("personagem_id"),
                            rs.getInt("forca"),
                            rs.getInt("destreza"),
                            rs.getInt("inteligencia"),
                            rs.getInt("constituicao"),
                            rs.getInt("carisma")
                    ));
                }
            }
        }
        return lista;
    }
}
