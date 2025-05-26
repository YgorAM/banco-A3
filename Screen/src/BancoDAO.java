//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao

import java.sql.*;
import java.util.*;

public class BancoDAO {
    private Connection conectar() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/database_banco";
        String user = "root";
        String password = "SENHA_REMOVIDA"; // Troque pela senha do seu MySQL
        return DriverManager.getConnection(url, user, password);
    }

    public void registrarTransacao(String numeroConta, String tipo, double valor, String descricao) {
        String sql = "INSERT INTO transacoes (numero_conta, tipo, valor, descricao) VALUES (?, ?, ?, ?)";
        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, numeroConta);
            stmt.setString(2, tipo);
            stmt.setDouble(3, valor);
            stmt.setString(4, descricao);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Transacao> obterHistorico(String numeroConta) {
        List<Transacao> lista = new ArrayList<>();
        String sql = "SELECT * FROM transacoes WHERE numero_conta = ? ORDER BY data DESC";
        try (Connection conn = conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, numeroConta);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Transacao t = new Transacao();
                t.setId(rs.getInt("id"));
                t.setNumeroConta(rs.getString("numero_conta"));
                t.setTipo(rs.getString("tipo"));
                t.setValor(rs.getDouble("valor"));
                t.setData(rs.getTimestamp("data"));
                t.setDescricao(rs.getString("descricao"));
                lista.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
