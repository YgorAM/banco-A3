import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;
import java.text.SimpleDateFormat;

public class BancoGUI extends JFrame {
    private String nome;
    private JLabel jsaldo;
    private JTable tabelaExtrato;
    private DefaultTableModel modeloExtrato;

    public BancoGUI() {
        // Configurações da janela
        setTitle("Banco - Tela Inicial");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(900, 600);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        // Obter informações do usuário
        user();

        // Label de nome do usuário
        JLabel banco = new JLabel("Ola, " + nome);
        banco.setFont(new Font("Arial", Font.BOLD, 20));
        banco.setForeground(Color.BLACK);
        banco.setBounds(150, 20, 250, 30);
        add(banco);

        // Label de saldo
        jsaldo = new JLabel("Saldo: R$ ");
        jsaldo.setFont(new Font("Arial", Font.PLAIN, 20));
        jsaldo.setForeground(new Color(0, 100, 0));
        jsaldo.setBounds(150, 60, 250, 25);
        add(jsaldo);

        // Atualiza o saldo do usuário
        atualizarSaldo();

        // Label de extrato
        JLabel jdados = new JLabel("EXTRATO DE CONTA");
        jdados.setFont(new Font("Arial Black", Font.PLAIN, 12));
        jdados.setForeground(new Color(0, 0, 0));
        jdados.setBounds(150, 90, 200, 25);
        add(jdados);

        // Criar tabela de extrato
        criarTabelaExtrato();

        // Painel lateral
        JPanel lateral = new JPanel();
        lateral.setBackground(new Color(70, 130, 180));
        lateral.setPreferredSize(new Dimension(120, getHeight()));
        lateral.setLayout(new BoxLayout(lateral, BoxLayout.Y_AXIS));
        lateral.setBounds(0, 0, 120, 600);
        add(lateral);

        // Botões laterais
        JButton btnMenu = new JButton("MENU");
        JButton btnTransferir = new JButton("TRANSFERIR");
        JButton btnDepositar = new JButton("DEPOSITAR");
        JButton btnSair = new JButton("SAIR");

        // Configurar botões
        botaoLateral(btnTransferir);
        botaoLateral(btnDepositar);
        botaoLateral(btnSair);
        botaoLateral(btnMenu);

        // Adicionar botões ao painel lateral
        lateral.add(Box.createVerticalStrut(20));
        lateral.add(btnMenu);
        lateral.add(Box.createVerticalStrut(30));
        lateral.add(btnTransferir);
        lateral.add(Box.createVerticalStrut(10));
        lateral.add(btnDepositar);
        lateral.add(Box.createVerticalStrut(100));
        lateral.add(btnSair);

        // Ação do botão Menu
        btnMenu.addActionListener((ActionEvent e) -> {
            new BancoGUI();
            dispose();
        });

        // Efeito hover para botão Menu
        btnMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMenu.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnMenu.setBackground(new Color(70, 130, 180));
            }
        });

        // Ação do botão Transferir
        btnTransferir.addActionListener((ActionEvent e) -> {
            new transferir();
            dispose();
        });

        // Efeito hover para botão Transferir
        btnTransferir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnTransferir.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnTransferir.setBackground(new Color(70, 130, 180));
            }
        });

        // Ação do botão Depositar
        btnDepositar.addActionListener((ActionEvent e) -> {
            new depositar();
            dispose();
        });

        // Efeito hover para botão Depositar
        btnDepositar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnDepositar.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnDepositar.setBackground(new Color(70, 130, 180));
            }
        });

        // Ação do botão Sair
        btnSair.addActionListener(e -> {
            int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?", "Aprovar",
                    JOptionPane.YES_NO_OPTION);
            if (resposta == JOptionPane.YES_OPTION) {
                dispose();
                new Screen();
            }
        });

        // Efeito hover para botão Sair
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

    private void criarTabelaExtrato() {
        // Modelo da tabela
        modeloExtrato = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        modeloExtrato.addColumn("Data/Hora");
        modeloExtrato.addColumn("Tipo");
        modeloExtrato.addColumn("Descricao"); // <- agora vem antes
        modeloExtrato.addColumn("Valor"); // <- agora vem depois

        // Tabela
        tabelaExtrato = new JTable(modeloExtrato);
        tabelaExtrato.setFont(new Font("Arial", Font.PLAIN, 12));
        tabelaExtrato.setRowHeight(25);

        // Definir largura das colunas
        tabelaExtrato.getColumnModel().getColumn(0).setPreferredWidth(150);
        tabelaExtrato.getColumnModel().getColumn(1).setPreferredWidth(100);
        tabelaExtrato.getColumnModel().getColumn(2).setPreferredWidth(300); // Descricao
        tabelaExtrato.getColumnModel().getColumn(3).setPreferredWidth(100); // Valor

        // Centralizar conteúdo das colunas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        tabelaExtrato.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        tabelaExtrato.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);

        // Configurar renderizador para cores
        tabelaExtrato.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                if (column == 3) { // <- nova posição da coluna "Valor"
                    String tipo = (String) table.getModel().getValueAt(row, 1);
                    if (tipo.equalsIgnoreCase("deposito")) {
                        c.setForeground(new Color(0, 100, 0)); // Verde para depósitos
                    } else {
                        c.setForeground(Color.RED); // Vermelho para transferências
                    }
                    c.setFont(c.getFont().deriveFont(Font.BOLD));
                } else {
                    c.setForeground(Color.BLACK);
                }

                return c;
            }
        });

        // ScrollPane para a tabela
        JScrollPane scrollPane = new JScrollPane(tabelaExtrato);
        scrollPane.setBounds(150, 120, 700, 400);
        add(scrollPane);

        // Carregar dados do extrato
        carregarExtrato();
    }

    private void carregarExtrato() {
        Usuario usuario = Sessao.getUsuarioLogado();
        if (usuario != null) {
            String cpf = usuario.getCpf();

            try (Connection conn = Conexao.conectar()) {
                // Consulta para obter todas as movimentações do usuário
                String sql = "SELECT data, tipo, valor, descricao FROM movimentacoes WHERE cpf_remetente = ? ORDER BY data DESC";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, cpf);

                ResultSet rs = stmt.executeQuery();

                // Limpar tabela
                modeloExtrato.setRowCount(0);

                // Formato para data
                SimpleDateFormat formatoData = new SimpleDateFormat("dd/MM/yyyy HH:mm");

                // Preencher tabela
                while (rs.next()) {
                    Timestamp dataHora = rs.getTimestamp("data");
                    String tipo = rs.getString("tipo");
                    double valor = rs.getDouble("valor");
                    String descricao = rs.getString("descricao");

                    // Corrigir encoding se necessário
                    tipo = tipo.replace("TransferA*ncia", "Transferencia");
                    tipo = tipo.replace("TransferÃªncia", "Transferencia");

                    modeloExtrato.addRow(new Object[] {
                            formatoData.format(dataHora),
                            tipo,
                            descricao, // agora aqui
                            String.format("R$ %,.2f", valor) // agora depois
                    });

                }

                rs.close();
                stmt.close();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Erro ao carregar extrato: " + e.getMessage(),
                        "Erro", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        }
    }

    // metodo para estilizar os botões laterais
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

    private void user() {
        Usuario usuario = Sessao.getUsuarioLogado();
        if (usuario != null) {
            String cpf = usuario.getCpf();

            try (Connection conn = Conexao.conectar()) {
                PreparedStatement stmt = conn
                        .prepareStatement("SELECT nomeCompleto FROM clientes WHERE cpfCompleto = ?");
                stmt.setString(1, cpf);
                ResultSet rs = stmt.executeQuery();

                if (rs.next()) {
                    nome = rs.getString("nomeCompleto");
                }

                rs.close();
                stmt.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void atualizarSaldo() {
        Usuario usuario = Sessao.getUsuarioLogado();
        if (usuario != null) {
            String cpf = usuario.getCpf();

            try (Connection conn = Conexao.conectar()) {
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
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}