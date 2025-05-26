// classe de conexao para o banco de dados MySQL
import java.sql.*;

public class Conexao {
    public static Connection conectar() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/database_banco";
        String usuario = "root";
        String senha = "SENHA_REMOVIDA"; // Troque pela senha do seu MySQL

        return DriverManager.getConnection(url, usuario, senha);
    }
}

