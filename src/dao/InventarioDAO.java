package dao;

import model.Inventario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InventarioDAO {

    public List<Inventario> listarPorPersonagem(int idPersonagem) throws Exception {
        List<Inventario> lista = new ArrayList<>();
        String sql = "SELECT * FROM inventario WHERE id_personagem = ?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idPersonagem);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Inventario(
                            rs.getInt("id_inventario"),
                            rs.getInt("id_personagem"),
                            rs.getString("nome_item"),
                            rs.getString("tipo"),
                            rs.getString("raridade"),
                            rs.getInt("quantidade")
                    ));
                }
            }
        }
        return lista;
    }

    public void salvar(Inventario i) throws Exception {
        String sql = "INSERT INTO inventario (id_personagem, nome_item, tipo, raridade, quantidade) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, i.getIdPersonagem());
            stmt.setString(2, i.getNomeItem());
            stmt.setString(3, i.getTipo());
            stmt.setString(4, i.getRaridade());
            stmt.setInt(5, i.getQuantidade());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) i.setId(rs.getInt(1));
            }
        }
    }

    public void atualizar(Inventario i) throws Exception {
        String sql = "UPDATE inventario SET nome_item=?, tipo=?, raridade=?, quantidade=? WHERE id_inventario=?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, i.getNomeItem());
            stmt.setString(2, i.getTipo());
            stmt.setString(3, i.getRaridade());
            stmt.setInt(4, i.getQuantidade());
            stmt.setInt(5, i.getId());
            stmt.executeUpdate();
        }
    }

    public void deletar(int id) throws Exception {
        String sql = "DELETE FROM inventario WHERE id_inventario=?";
        try (Connection conn = ConexaoMySQL.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
