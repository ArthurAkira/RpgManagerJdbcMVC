package dao;
import java.sql.*;
class ConexaoMySQL {
    private static final String URL = "jdbc:mysql://localhost:3306/rpg_manager";
    private static final String USER = "root";
    private static final String PASS = "";
    static private String DATABASE = "rpg_manager";

    public static Connection conectar() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
    public static void fechar(Connection con) {
        if (con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
