package login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserFixed {

    private static final String JDBC_URL = "jdbc:mysql://127.0.0.1:3306/test";
    private static final String DB_USER = "lopes";
    private static final String DB_PASS = "123";

    public String nome = "";
    public boolean result = false;

    public Connection conectarBD() {
        try {
            return DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
            return null;
        }
    }

    public boolean verificarUsuario(String login, String senha) {
        String sql = "SELECT nome FROM usuarios WHERE login = ? AND senha = ?;";
        try (Connection conn = conectarBD()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, login);
                pst.setString(2, senha);

                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()) {
                        this.result = true;
                        this.nome = rs.getString("nome");
                    } else {
                        this.result = false;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Erro SQL: " + e.getMessage());
            this.result = false;
        }

        return this.result;
    }
}
