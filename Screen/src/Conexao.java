
import java.sql.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Conexao {

    public static Connection conectar() throws SQLException {

        Properties propriedades = new Properties();

        try (FileInputStream arquivo = new FileInputStream("config/database.properties")) {
            propriedades.load(arquivo);
        } catch (IOException e) {
            throw new SQLException("Erro ao carregar as configurações do banco de dados.", e);
        }

        String url = propriedades.getProperty("db.url");
        String usuario = propriedades.getProperty("db.user");
        String senha = propriedades.getProperty("db.password");

        return DriverManager.getConnection(url, usuario, senha);
    }
}
