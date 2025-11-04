package dao;

import model.Missao;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MissaoDAO {

    // Listar missões de um personagem
    public List<Missao> listarPorPersonagem(int idPersonagem) throws Exception {
        List<Missao> lista = new ArrayList<>();
        String sql = "SELECT * FROM missoes WHERE id_personagem = ?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPersonagem);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Missao(
                            rs.getInt("id_missao"),
                            rs.getInt("id_personagem"),
                            rs.getString("nome_missao"),
                            rs.getString("descricao"),
                            rs.getString("recompensa"),
                            rs.getString("status")
                    ));
                }
            }
        }
        return lista;
    }

    // Salvar nova missão
    public void salvar(Missao m) throws Exception {
        String sql = "INSERT INTO missoes (id_personagem, nome_missao, descricao, recompensa, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, m.getIdPersonagem());
            stmt.setString(2, m.getNomeMissao());
            stmt.setString(3, m.getDescricao());
            stmt.setString(4, m.getRecompensa());
            stmt.executeUpdate();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) m.setIdMissao(rs.getInt(1));
            }
        }
    }

    // Atualizar missão
    public void atualizar(Missao m) throws Exception {
        String sql = "UPDATE missoes SET nome_missao=?, descricao=?, recompensa=?, status=? WHERE id_missao=?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, m.getNomeMissao());
            stmt.setString(2, m.getDescricao());
            stmt.setString(3, m.getRecompensa());
            stmt.setInt(5, m.getIdMissao());
            stmt.executeUpdate();
        }
    }

    // Deletar missão
    public void deletar(int idMissao) throws Exception {
        String sql = "DELETE FROM missoes WHERE id_missao = ?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idMissao);
            stmt.executeUpdate();
        }
    }



    // Concluir missão: atualiza status para "Concluída"
    public void concluirMissao(int idPersonagem, int idMissao) throws Exception {
        String sql = "UPDATE missoes SET status='Concluída' WHERE id_missao=? AND id_personagem=?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idMissao);
            stmt.setInt(2, idPersonagem);
            stmt.executeUpdate();
        }
    }

    public Missao buscarPorNomeEPersonagem(String nome, int idPersonagem) throws Exception {
        Connection conn = ConexaoMySQL.conectar();
        String sql = "SELECT * FROM missoes WHERE nome_missao = ? AND id_personagem = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, nome);
        stmt.setInt(2, idPersonagem);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            Missao m = new Missao();
            m.setIdMissao(rs.getInt("id_missao"));
            m.setNomeMissao(rs.getString("nome_missao"));
            m.setRecompensa(rs.getString("recompensa")); // <- ⚠️ essa linha precisa existir
            return m;
        }
        return null;
    }


    public void deletarPorNomeEPersonagem(String nome, int idPersonagem) throws Exception {
        String sql = "DELETE FROM missoes WHERE nome_missao = ? AND id_personagem = ?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            stmt.setInt(2, idPersonagem);
            stmt.executeUpdate();
        }
    }

}
