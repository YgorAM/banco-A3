import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BancoGUI extends JFrame {
    String nome;

    private JLabel jsaldo;

    public BancoGUI() {
        // Configurações da janela
        setTitle("Banco - Tela Inicial");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(500, 450);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        user();
        // label de nome do usuário
        JLabel banco = new JLabel("Ola, " + nome);
        banco.setFont(new Font("Arial", Font.BOLD, 20));
        banco.setForeground(Color.BLACK);
        banco.setBounds(150, 20, 250, 30);
        add(banco);

        // label de saldo
        jsaldo = new JLabel("Saldo: R$ ");
        jsaldo.setFont(new Font("Arial", Font.PLAIN, 20));
        jsaldo.setForeground(new Color(0, 100, 0));
        jsaldo.setBounds(150, 60, 250, 25);
        add(jsaldo);

        // Atualiza o saldo do usuário
        atualizarSaldo();

        // label de extrato
        JLabel jdados = new JLabel("EXTRATO DE CONTA");
        jdados.setFont(new Font("Arial Black", Font.PLAIN, 12));
        jdados.setForeground(new Color(0, 0, 0));
        jdados.setBounds(150, 90, 200, 25);
        add(jdados);

        // painel lateral
        JPanel lateral = new JPanel();
        lateral.setBackground(new Color(70, 130, 180));
        lateral.setPreferredSize(new Dimension(120, getHeight()));
        lateral.setLayout(new BoxLayout(lateral, BoxLayout.Y_AXIS));
        lateral.setBounds(0, 0, 120, 450);
        add(lateral);

        // Nomes dos botões laterais
        JButton btnMenu = new JButton("MENU");
        JButton btnTransferir = new JButton("TRANSFERIR");
        JButton btnExtrato = new JButton("DEPOSITAR");
        JButton btnSair = new JButton("SAIR");

        botaoLateral(btnTransferir);
        botaoLateral(btnExtrato);
        botaoLateral(btnSair);
        botaoLateral(btnMenu);

        lateral.add(Box.createVerticalStrut(20));
        lateral.add(btnMenu);
        lateral.add(Box.createVerticalStrut(30));
        lateral.add(btnTransferir);
        lateral.add(Box.createVerticalStrut(10));
        lateral.add(btnExtrato);
        lateral.add(Box.createVerticalStrut(100));
        lateral.add(btnSair);

        // ação do botão Menu
        btnMenu.addActionListener((ActionEvent e) -> {
            new BancoGUI();
            dispose();
        });

        // Efeito para mudar a cor do botão ao passar o mouse
        btnMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMenu.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMenu.setBackground(new Color(70, 130, 180));
            }
        });

        // ação do botão Transferir
        btnTransferir.addActionListener((ActionEvent e) -> {
            new transferir();
            dispose();
        });

        // Efeito para mudar a cor do botão ao passar o mouse
        btnTransferir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnTransferir.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnTransferir.setBackground(new Color(70, 130, 180));
            }
        });

        // ação do botão Extrato
        btnExtrato.addActionListener((ActionEvent e) -> {
            new depositar();
            dispose();
        });
        // Efeito para mudar a cor do botão ao passar o mouse
        btnExtrato.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnExtrato.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnExtrato.setBackground(new Color(70, 130, 180));
            }
        });

        // ação do botão Sair
        btnSair.addActionListener(e -> {
            int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?", "Aprovar",
                    JOptionPane.YES_NO_OPTION);
            if (resposta == JOptionPane.YES_OPTION) {
                // Se o usuário confirmar, fecha a janela e abre a tela inicial
                dispose(); // Fecha a janela
                new Screen(); // Volta para a tela de login
            }
        });
        // Efeito para mudar a cor do botão ao passar o mouse
        btnSair.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSair.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSair.setBackground(new Color(70, 130, 180));
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void botaoLateral(JButton botao) {
        botao.setBackground(new Color(70, 130, 180));
        botao.setForeground(Color.BLACK);
        botao.setFont(new Font("Arial", Font.BOLD, 12));
        botao.setFocusPainted(false);
        botao.setBorder(new LineBorder(new Color(70, 130, 180), 1));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(170, 60));
        botao.setPreferredSize(new Dimension(170, 60));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BancoGUI());
    }

    public void user() {
        Usuario usuario = Sessao.getUsuarioLogado();
        if (usuario != null) {
            String cpf = usuario.getCpf();

            try {
                Connection conn = Conexao.conectar(); // Aqui usa seu método já existente Para conectar ao banco
                PreparedStatement stmt = conn
                        .prepareStatement("SELECT nomeCompleto FROM clientes WHERE cpfCompleto = ?");
                stmt.setString(1, cpf);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    nome = rs.getString("nomeCompleto");

                }

                rs.close();
                stmt.close();
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void atualizarSaldo() {
        Usuario usuario = Sessao.getUsuarioLogado();
        if (usuario != null) {
            String cpf = usuario.getCpf();

            try {
                Connection conn = Conexao.conectar(); // Aqui usa seu método já existente Para conectar ao banco
                PreparedStatement stmt = conn.prepareStatement("SELECT saldo FROM contas WHERE cpfCompleto = ?");
                stmt.setString(1, cpf);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    double saldo = rs.getDouble("saldo");
                    String saldoFormatado = String.format("Saldo: R$ %,.2f", saldo);
                    jsaldo.setText(saldoFormatado);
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