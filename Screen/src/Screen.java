import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Screen extends JFrame {
    private String senha;

    public Screen() {
        setTitle("Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        // Painel principal
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        panel.setBackground(Color.WHITE);
        panel.setBounds(50, 100, 50, 100);
        // panel.setLayout(null);

        // Imagem pequena centralizada
        JLabel imageLabel = loadImagem(
                "C:\\Users\\ygord\\OneDrive\\Documentos\\ProjetoJava\\banco-A3\\Screen\\src\\banco.png", 35, 35);
        // imageLabel.setBounds(750,20,60,60);
        if (imageLabel != null) {
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(imageLabel);
        }

        // Campo usuário
        JTextField username = new JTextField();
        username.setPreferredSize(new Dimension(220, 40));
        username.setMaximumSize(new Dimension(220, 40));
        username.setAlignmentX(Component.CENTER_ALIGNMENT);
        username.setBorder(BorderFactory.createTitledBorder("CPF"));
        username.setBackground(Color.WHITE);
        username.setForeground(Color.BLACK);

        // Campo senha
        JPasswordField password = new JPasswordField();
        password.setPreferredSize(new Dimension(220, 40));
        password.setMaximumSize(new Dimension(220, 40));
        password.setAlignmentX(Component.CENTER_ALIGNMENT);
        password.setBorder(BorderFactory.createTitledBorder("Senha"));
        password.setBackground(Color.WHITE);
        password.setForeground(Color.BLACK);

        JCheckBox view = new JCheckBox("Mostrar senha");
        view.setAlignmentX(Component.CENTER_ALIGNMENT);
        view.setBackground(Color.WHITE);
        view.setForeground(Color.BLACK);

        // Botão login
        JButton loginButton = new JButton("Entrar");
        loginButton.setMaximumSize(new Dimension(80, 40));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setBounds(100, 100, 100, 100);
        loginButton.setBackground(new Color(100, 160, 220)); // Azul claro
        loginButton.setForeground(Color.BLACK); // Texto preto
        loginButton.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 50), 1));

        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(100, 160, 220));
            }
        });

        JButton registerButton = new JButton("Registrar");
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setBounds(100, 150, 20, 20);
        registerButton.setBackground(new Color(100, 160, 220)); // Azul claro
        registerButton.setForeground(Color.BLACK); // Texto preto
        registerButton.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 50), 1));

        registerButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(120, 180, 240));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(100, 160, 220));
            }
        });

        panel.add(Box.createVerticalStrut(20));
        panel.add(username);
        panel.add(Box.createVerticalStrut(10));
        panel.add(password);
        panel.add(Box.createVerticalStrut(15));

        panel.add(view);
        panel.add(Box.createVerticalStrut(20));
        // separar os botões
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(loginButton);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(registerButton);

        add(panel, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null); // centraliza
        setVisible(true);

        // Adicionando ação ao botão de registrar
        registerButton.addActionListener((ActionEvent e) -> {
            new Screen2();
            dispose();
        });

        // Adicionando ação ao botão de login
        loginButton.addActionListener((ActionEvent e) -> {
            String cpfCompleto = username.getText();
            String senhaCompleta = new String(password.getPassword());
            try (Connection conn = Conexao.conectar()) {
                String sql = "SELECT * FROM clientes WHERE cpfCompleto = ? AND senhaCompleta = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, cpfCompleto);
                stmt.setString(2, senhaCompleta);

                

                senha = senhaCompleta; // Armazena a senha para uso posterior

                if (!senha.equals(new String(password.getPassword()))) {
                    JOptionPane.showMessageDialog(this, "Senha incorreta.", "Erro", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                ResultSet rs = stmt.executeQuery();
                if (rs.next()) {
                    Usuario usuario = new Usuario(cpfCompleto); // Pegue do banco de dados
                    Sessao.login(usuario);

                    JOptionPane.showMessageDialog(this, "Login bem-sucedido!");
                    // Aqui você pode abrir a próxima tela
                    new BancoGUI();
                    dispose();

                } else {
                    JOptionPane.showMessageDialog(this, "Nome ou senha incorretos.");
                    new Screen();
                    dispose();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Erro ao conectar.");
            }

        });

        view.addActionListener(e -> {
            if (view.isSelected()) {
                password.setEchoChar((char) 0);
            } else {
                password.setEchoChar('*');
            }
        }

        );
    }

    public static JLabel loadImagem(String path, int largura, int altura) {
        try {
            BufferedImage original = ImageIO.read(new File(path));
            Image scaled = original.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
            return new JLabel(new ImageIcon(scaled));
        } catch (IOException e) {
            System.out.println("Erro: " + e.getMessage());
            return null;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Screen::new);

    }
}