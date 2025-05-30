import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.border.LineBorder;

public class transferir extends JFrame {
// Variáveis para armazenar o saldo e os dados do usuário
    // JLabel para exibir o saldo do usuário logado
    private JLabel jsaldo;
    double dinheiro;
    String cpfD;
    Double valorD;

    public transferir() {

        // Configurações da janela
        setTitle("Banco - Tela de Transferencia");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(500, 450);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // label de título
        JLabel banco = new JLabel("TRANSFERENCIA");
        banco.setFont(new Font("Arial", Font.BOLD, 22));
        banco.setForeground(Color.BLACK);
        banco.setBounds(150, 20, 250, 30);
        add(banco);

        // label de saldo
        jsaldo = new JLabel("Saldo: R$ ");
        jsaldo.setFont(new Font("Arial", Font.PLAIN, 20));
        jsaldo.setForeground(new Color(0, 100, 0));
        jsaldo.setBounds(150, 60, 250, 25);
        add(jsaldo);

        // Atualiza o saldo do usuário logado
        atualizarSaldo();

        // label de instruções
        JLabel jdados = new JLabel("INSIRA OS DADOS ABAIXO");
        jdados.setFont(new Font("Arial Black", Font.PLAIN, 12));
        jdados.setForeground(new Color(0, 0, 0));
        jdados.setBounds(150, 90, 200, 25);
        add(jdados);

        // Label CPF do destinatário
        JLabel cpfLabel = new JLabel("CPF do destinatario:");
        cpfLabel.setBounds(150, 130, 150, 25);
        add(cpfLabel);

        // Campo de texto CPF
        JTextField cpfField = new JTextField();
        cpfField.setBounds(150, 160, 200, 25);
        add(cpfField);

        // Label Valor
        JLabel valorLabel = new JLabel("Valor a transferir:");
        valorLabel.setBounds(150, 200, 150, 25);
        add(valorLabel);

        // Campo de texto Valor
        JTextField valorField = new JTextField();
        valorField.setBounds(150, 230, 200, 25);
        add(valorField);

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

            // Verifica se os campos estão preenchidos
            String cpfDestinatario = cpfField.getText();
            String valorStr = valorField.getText();

            double valor1 = Double.parseDouble(valorStr);

            // Se o valor for menor ou igual a zero, exibe mensagem de erro
            if (valor1 <= 0) {

                JOptionPane.showMessageDialog(this, "O valor deve ser maior que zero.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Verifica se o valor é maior que o saldo disponível
            if (valor1 > dinheiro) {

                JOptionPane.showMessageDialog(this, "Saldo insuficiente para realizar a transferência.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Verifica se o CPF do destinatário é válido
            if (cpfDestinatario.length() != 11) {
                JOptionPane.showMessageDialog(this, "CPF inválido. Deve conter 11 dígitos.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
                new transferir();
                dispose();
                return;
            } 
            // Verifica se os campos estão vazios
            else if (cpfDestinatario.isEmpty() || valorStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, preencha todos os campos.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
                new transferir();
                dispose();
                return;
            } else if (cpfDestinatario.equals(Sessao.getUsuarioLogado().getCpf())) {
                // Verifica se o CPF do destinatário é o mesmo do usuário logado
                JOptionPane.showMessageDialog(this, "Voce nao pode transferir para si mesmo.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
                new transferir();
                dispose();
                return;
            }

            // busca o CPF do destinatário no banco de dados e realiza a transferência
            try {
                double valor = Double.parseDouble(valorStr); // Converte valor para número

                try (Connection conn = Conexao.conectar()) {
                    String sql = "SELECT saldo FROM contas WHERE cpfCompleto = ?";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setString(1, cpfDestinatario);

                    ResultSet rs = stmt.executeQuery();

                    if (rs.next()) {
                        double saldoDestinatario = rs.getDouble("saldo");

                        // lógica de transferência
                        saldoDestinatario += valor;

                        // atualizar o saldo do destinatário
                        try (Connection conn2 = Conexao.conectar()) {
                            String updateSql = "UPDATE contas SET saldo = ? WHERE cpfCompleto = ?";
                            PreparedStatement updateStmt = conn2.prepareStatement(updateSql);
                            updateStmt.setDouble(1, saldoDestinatario);
                            updateStmt.setString(2, cpfDestinatario);
                            updateStmt.executeUpdate();
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            JOptionPane.showMessageDialog(this, "Erro ao fazer a tranferencia", "Erro",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        // Atualiza o saldo do usuário logado
                        try (Connection conn3 = Conexao.conectar()) {
                            String updateSql = "UPDATE contas SET saldo = saldo - ? WHERE cpfCompleto = ?";
                            PreparedStatement updateStmt = conn3.prepareStatement(updateSql);
                            updateStmt.setDouble(1, valor);
                            updateStmt.setString(2, Sessao.getUsuarioLogado().getCpf());
                            updateStmt.executeUpdate();
                        } catch (Exception ex) {
                            ex.printStackTrace();
                            JOptionPane.showMessageDialog(this, "Erro ao atualizar seu saldo.", "Erro",
                                    JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        // Armazena os dados da transação para o extrato
                        cpfD = cpfDestinatario;
                        valorD = valor;

                        extrato(); // Registra a transação no extrato
                        atualizarSaldo(); // Atualiza o saldo do usuário logado na interface após a transferência

                        // Limpa os campos de entrada
                        valorField.setText("");
                        cpfField.setText("");

                        // Exibe mensagem de sucesso
                        JOptionPane.showMessageDialog(this,
                                "Transacao ocorrida com sucesso");
                    } else {
                        JOptionPane.showMessageDialog(this, "CPF não encontrado.", "Erro", JOptionPane.ERROR_MESSAGE);
                    }

                    rs.close();
                    stmt.close();
                }

                // tratamento de erros
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Valor inválido. Digite um número.", "Erro",
                        JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao realizar consulta.", "Erro", JOptionPane.ERROR_MESSAGE);
            }

        });

        btnCancelar.addActionListener(e -> {
            valorField.setText("");
            cpfField.setText("");
        });

        // efeito mouse hover no botão Transferir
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

        JPanel lateral = new JPanel();
        lateral.setBackground(new Color(70, 130, 180));
        lateral.setPreferredSize(new Dimension(120, getHeight()));
        lateral.setLayout(new BoxLayout(lateral, BoxLayout.Y_AXIS));
        lateral.setBounds(0, 0, 120, 450);
        add(lateral);

        JButton btnMenu = new JButton("MENU");
        JButton btnTransferir = new JButton("TRANSFERIR");
        JButton btnDepositar = new JButton("DEPOSITAR");
        JButton btnSair = new JButton("SAIR");

        botaoLateral(btnTransferir);
        botaoLateral(btnDepositar);
        botaoLateral(btnSair);
        botaoLateral(btnMenu);

        // Adiciona os botões ao painel lateral
        lateral.add(Box.createVerticalStrut(20));
        lateral.add(btnMenu);
        lateral.add(Box.createVerticalStrut(30));
        lateral.add(btnTransferir);
        lateral.add(Box.createVerticalStrut(10));
        lateral.add(btnDepositar);
        lateral.add(Box.createVerticalStrut(100));
        lateral.add(btnSair);

        // ação do botão Menu
        btnMenu.addActionListener((ActionEvent e) -> {
            new BancoGUI();
            dispose();
        });

        // efeito mouse hover no botão Menu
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

        // efeito mouse hover no botão Transferir
        btnTransferir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnTransferir.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnTransferir.setBackground(new Color(70, 130, 180));
            }
        });

        // ação do botão Depositar
        btnDepositar.addActionListener((ActionEvent e) -> {
            new depositar();
            dispose();
        });
        // efeito mouse hover no botão Depositar
        btnDepositar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnDepositar.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnDepositar.setBackground(new Color(70, 130, 180));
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
        // efeito mouse hover no botão Sair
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

    // Método para estilizar os botões laterais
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

    // Método para atualizar o saldo do usuário logado e exibi-lo na interface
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
                    dinheiro = saldo;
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
        String tipo = "Transferencia";
        String descricao = "Enviado para " + cpfD;

        try (Connection conn4 = Conexao.conectar()) {
            String sql = "INSERT INTO movimentacoes (cpf_remetente, tipo, valor, descricao) VALUES (?, ?, ?, ?)";

            PreparedStatement insertStmt = conn4.prepareStatement(sql);
            insertStmt.setString(1, Sessao.getUsuarioLogado().getCpf());
            insertStmt.setString(2, tipo);
            insertStmt.setDouble(3, valorD);
            insertStmt.setString(4, descricao);

            insertStmt.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao registrar a transacao.", "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }


        try (Connection conn5 = Conexao.conectar()) {
            String sql = "INSERT INTO movimentacoes (cpf_remetente, tipo, valor, descricao) VALUES (?, ?, ?, ?)";

            PreparedStatement insertStmt = conn5.prepareStatement(sql);
            insertStmt.setString(1, cpfD);
            insertStmt.setString(2, "Recebimento");
            insertStmt.setDouble(3, valorD);
            insertStmt.setString(4, "Recebido de " + Sessao.getUsuarioLogado().getCpf());

            insertStmt.executeUpdate();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao registrar a transacao do destinatario.", "Erro",
                    JOptionPane.ERROR_MESSAGE);
            
        } 
    }

}