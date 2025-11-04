package dao;
import model.Personagem;

import javax.swing.plaf.nimbus.State;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class PersonagemDao {
    public void salvar(Personagem p) throws Exception {
        String sql = "INSERT INTO personagem (nome, classe, raca, genero, nivel, idade, imagem, dinheiro) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getClasse());
            stmt.setString(3, p.getRaca());
            stmt.setString(4, p.getGenero());
            stmt.setInt(5, p.getNivel());
            stmt.setInt(6, p.getIdade());
            stmt.setString(7, p.getImagePath());
            stmt.setInt(8, p.getDinheiro());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) p.setId(rs.getInt(1));
            }
        }
    }

    public void atualizar(Personagem p) throws Exception {
        String sql = "UPDATE personagem SET nome=?, classe=?, raca=?, genero=?, nivel=?, idade=?, imagem=?, dinheiro=? WHERE id=?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getClasse());
            stmt.setString(3, p.getRaca());
            stmt.setString(4, p.getGenero());
            stmt.setInt(5, p.getNivel());
            stmt.setInt(6, p.getIdade());
            stmt.setString(7, p.getImagePath());
            stmt.setInt(8, p.getDinheiro());
            stmt.setInt(9, p.getId());
            stmt.executeUpdate();
        }
    }


    public void deletar(int id) throws Exception {
        String sql = "DELETE FROM personagem WHERE id = ?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }


    public Personagem buscarPorId(int id) throws Exception {
        String sql = "SELECT * FROM personagem WHERE id = ?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Personagem(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("classe"),
                            rs.getString("raca"),
                            rs.getInt("nivel"),
                            rs.getString("genero"),
                            rs.getInt("idade"),
                            rs.getString("imagem"),
                            rs.getInt("dinheiro") // novo campo
                    );
                }
            }
        }
        return null;
    }


    public List<Personagem> listar() throws Exception {
        List<Personagem> lista = new ArrayList<>();
        Connection conn = ConexaoMySQL.conectar();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("Select * from personagem");

        while (rs.next()) {
            lista.add(new Personagem(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getString("classe"),
                    rs.getString("raca"),
                    rs.getInt("nivel"),
                    rs.getString("genero"),
                    rs.getInt("idade"),
                    rs.getString("imagem"),
                    rs.getInt("dinheiro")
            ));
        }
        conn.close();
        return lista;
    }
}
