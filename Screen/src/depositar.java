import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.border.LineBorder;

public class depositar extends JFrame {
    private JLabel jsaldo;
    private JTextField campoValor;
    private JRadioButton dinheiroRadio, chequeRadio;
    String metodo;
    double valor;

    public depositar() {
        // Configurações da janela
        setTitle("Banco - Tela de deposito");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(500, 450);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // label de título
        JLabel banco = new JLabel("DEPOSITAR");
        banco.setFont(new Font("Arial", Font.BOLD, 22));
        banco.setForeground(Color.BLACK);
        banco.setBounds(150, 20, 250, 30);
        add(banco);

        // label de saldo
        jsaldo = new JLabel("Saldo: R$ ");
        jsaldo.setFont(new Font("Arial", Font.PLAIN, 20));
        jsaldo.setForeground(new Color(0, 100, 0));
        jsaldo.setBounds(150, 60, 250, 30);
        add(jsaldo);
        atualizarSaldo();

        JLabel insirLabel = new JLabel("INSIRA OS DADOS ABAIXO");
        insirLabel.setFont(new Font("Arial Black", Font.PLAIN, 12));
        insirLabel.setBounds(150, 90, 200, 25);
        add(insirLabel);

        // Instrução
        JLabel instrucao = new JLabel("Valor do Deposito (minimo R$ 10,00):");
        instrucao.setFont(new Font("Arial", Font.PLAIN, 14));
        instrucao.setBounds(150, 110, 250, 20);
        add(instrucao);

        // Campo de valor
        campoValor = new JTextField();
        campoValor.setBounds(150, 140, 180, 30);
        add(campoValor);

        // Métodos de pagamento
        JLabel metodoLabel = new JLabel("Metodo:");
        metodoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        metodoLabel.setBounds(150, 190, 100, 20);
        add(metodoLabel);

        dinheiroRadio = new JRadioButton("Dinheiro");
        dinheiroRadio.setBounds(150, 215, 100, 25);
        dinheiroRadio.setSelected(true);
        dinheiroRadio.setBackground(Color.WHITE);
        add(dinheiroRadio);

        chequeRadio = new JRadioButton("Cheque");
        chequeRadio.setBounds(250, 215, 100, 25);
        chequeRadio.setBackground(Color.WHITE);
        add(chequeRadio);

        ButtonGroup grupoMetodo = new ButtonGroup();
        grupoMetodo.add(dinheiroRadio);
        grupoMetodo.add(chequeRadio);

        // Botões
        JButton btnConfirmar = new JButton("CONFIRMAR");
        btnConfirmar.setBounds(150, 270, 130, 35);
        btnConfirmar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnConfirmar.setBackground(new Color(100, 160, 220));
        btnConfirmar.setForeground(Color.BLACK);
        btnConfirmar.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 50), 1));
        btnConfirmar.setFocusPainted(false);
        add(btnConfirmar);

        JButton btnCancelar = new JButton("CANCELAR");
        btnCancelar.setBounds(290, 270, 130, 35);
        btnCancelar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnCancelar.setBackground(new Color(100, 160, 220));
        btnCancelar.setForeground(Color.BLACK);
        btnCancelar.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 50), 1));
        btnCancelar.setFocusPainted(false);
        add(btnCancelar);

        // Ação do botão Confirmar
        btnConfirmar.addActionListener((ActionEvent e) -> {


            String senha;
            String input = JOptionPane.showInputDialog("Digite sua senha:");

            try (Connection conn = Conexao.conectar()) {
                // Verifica se a senha está correta
                String sql = "SELECT senhaCompleta FROM clientes WHERE cpfCompleto = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, Sessao.getUsuarioLogado().getCpf());
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    senha = rs.getString("senhaCompleta");
                    if (!senha.equals(input)) {
                        JOptionPane.showMessageDialog(this, "Senha incorreta.", "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Usuário não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao verificar a senha.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }




            String valorStr = campoValor.getText().replace(",", ".").trim();
            try {
                 valor = Double.parseDouble(valorStr);
                if (valor < 10.0) {
                    JOptionPane.showMessageDialog(this, "O valor minimo para deposito e R$ 10,00.");
                    return;
                }

                metodo = dinheiroRadio.isSelected() ? "Dinheiro" : "Cheque";

                // Atualizar saldo no banco
                Usuario usuario = Sessao.getUsuarioLogado();
                if (usuario != null) {
                    Connection conn = Conexao.conectar();
                    PreparedStatement stmt = conn.prepareStatement("UPDATE contas SET saldo = saldo + ? WHERE cpfCompleto = ?");
                    stmt.setDouble(1, valor);
                    stmt.setString(2, usuario.getCpf());
                    stmt.executeUpdate();

                    stmt.close();
                    conn.close();
                }

                JOptionPane.showMessageDialog(this, "Deposito de R$ " + String.format("%.2f", valor) + " realizado via " + metodo + ".");
                campoValor.setText("");
                atualizarSaldo();
                extrato();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor, insira um valor valido.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao realizar o deposito.");
            }
        });

        // Ação do botão Cancelar
        btnCancelar.addActionListener(e -> {
            campoValor.setText("");
            dinheiroRadio.setSelected(true);
        });

        // efeito mouse hover no botão Confirmar
        btnConfirmar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnConfirmar.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnConfirmar.setBackground(new Color(100, 160, 220));
            }
        });

        // efeito mouse hover no botão Cancelar
        btnCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnCancelar.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnCancelar.setBackground(new Color(100, 160, 220));
            }
        });

        // Painel lateral (sem alterações)
        JPanel lateral = new JPanel();
        lateral.setBackground(new Color(70, 130, 180));
        lateral.setLayout(new BoxLayout(lateral, BoxLayout.Y_AXIS));
        lateral.setBounds(0, 0, 120, 450);
        add(lateral);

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

        // Ações dos botões laterais (sem alterações)
        btnMenu.addActionListener((ActionEvent e) -> {
            new BancoGUI();
            dispose();
        });
        btnTransferir.addActionListener((ActionEvent e) -> {
            new transferir();
            dispose();
        });
        btnExtrato.addActionListener((ActionEvent e) -> {
            new depositar();
            dispose();
        });
        btnSair.addActionListener(e -> {
            int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?", "Aprovar",
                    JOptionPane.YES_NO_OPTION);
            if (resposta == JOptionPane.YES_OPTION) {
                dispose();
                new Screen();
            }
        });

        // Efeitos de hover nos botões laterais
        JButton[] botoesLaterais = {btnMenu, btnTransferir, btnExtrato, btnSair};
        for (JButton botao : botoesLaterais) {
            botao.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    botao.setBackground(new Color(120, 180, 240));
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    botao.setBackground(new Color(70, 130, 180));
                }
            });
        }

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

    // Método para atualizar o saldo do usuário logado na tela de extrato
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

    // Método para registrar a transação no extrato
    public void extrato() {
        String tipo = "deposito";
        String descricao = "deposito recebido via " + metodo ; ;

        try (Connection conn4 = Conexao.conectar()) {
            String sql = "INSERT INTO movimentacoes (cpf_remetente, tipo, valor, descricao) VALUES (?, ?, ?, ?)";

            PreparedStatement insertStmt = conn4.prepareStatement(sql);
            insertStmt.setString(1, Sessao.getUsuarioLogado().getCpf());
            insertStmt.setString(2, tipo);
            insertStmt.setDouble(3, valor);
            insertStmt.setString(4, descricao);

            insertStmt.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao registrar a transacao.", "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}