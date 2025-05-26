import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



public class BancoGUI extends JFrame {

    private JLabel jsaldo;

    public BancoGUI() {
        setTitle("TadeuBank");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(400, 350);
        setLayout(null); // Layout manual
        getContentPane().setBackground(Color.decode("#E6CCFF"));

         
         JLabel banco = new JLabel("Olá, usuário!");
         banco.setFont(new Font("Arial", Font.BOLD, 30));
         banco.setForeground(Color.WHITE);
         banco.setBounds(100, 20, 250, 30);
         add(banco);

        // Label do saldo
        jsaldo = new JLabel("Saldo: R$ 0.00");
        jsaldo.setFont(new Font("Arial", Font.PLAIN, 16));
        jsaldo.setForeground(Color.WHITE);
        jsaldo.setBounds(130, 60, 200, 25);
        add(jsaldo);

        atualizarSaldo();


        setTitle("TadeuBank");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(400, 350);
        setLayout(null); // Apenas layout nulo (manual)
        getContentPane().setBackground(Color.decode("#E6CCFF"));
        
        

        // saldo
        JLabel jsaldo = new JLabel("Saldo: R$ " );
        jsaldo.setFont(new Font("Arial", Font.PLAIN, 16));
        jsaldo.setForeground(Color.WHITE);
        jsaldo.setBounds(130, 60, 200, 25);
        add(jsaldo);

        // botões Transferir e Extrato lado a lado
        JButton btnTransferir = new JButton("TRANSFERIR");
        JButton btnExtrato = new JButton("EXTRATO");

        JButton[] botoes = {btnTransferir, btnExtrato};
        int x = 60;
        for (JButton btn : botoes) {
            btn.setBackground(new Color(160, 130, 220));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Arial", Font.BOLD, 14));
            btn.setFocusPainted(false);
            // Borda arredondada (o último parâmetro é o raio)
            btn.setBorder(new LineBorder(Color.decode("#E6CCFF"), 2, true));
            btn.setBounds(x, 135, 130, 35);
            add(btn);
            x += 140;
        }

        // botão Sair 
        JButton btnSair = new JButton("SAIR");
        btnSair.setBackground(new Color(160, 130, 220));
        btnSair.setForeground(Color.WHITE);
        btnSair.setFont(new Font("Arial", Font.BOLD, 14));
        btnSair.setFocusPainted(false);
        btnSair.setBounds(140, 200, 100, 35); // Centralizado mais abaixo
        // Borda arredondada (o último parâmetro é o raio)
        btnSair.setBorder(new LineBorder(Color.decode("#E6CCFF"), 2, true));
        add(btnSair);

        setLocationRelativeTo(null);
        setVisible(true);

        // Ação do botão Sair
        btnSair.addActionListener(e -> {
            int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?", "Confirmação", JOptionPane.YES_NO_OPTION);
            if (resposta == JOptionPane.YES_OPTION) {
                dispose(); // Fecha a janela
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(BancoGUI::new);
    }


    private void atualizarSaldo() {
    Usuario usuario = Sessao.getUsuarioLogado();
    if (usuario != null) {
        String cpf = usuario.getCpf();

        try {
            Connection conn = Conexao.conectar(); // Aqui usa seu método já existente
            PreparedStatement stmt = conn.prepareStatement("SELECT saldo FROM contas WHERE cpfCompleto = ?");
            stmt.setString(1, cpf);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                double saldo = rs.getDouble("saldo");
                jsaldo.setText("Saldo: R$ " + saldo);
            }

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


}