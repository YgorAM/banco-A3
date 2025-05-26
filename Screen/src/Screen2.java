import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Random;

public class Screen2 extends JFrame {
    public Screen2() {

        setTitle("Cadastro");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        setResizable(false);

        //painel
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new BoxLayout(jPanel, BoxLayout.Y_AXIS));
        jPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));
        jPanel.setBackground(Color.decode("#E6CCFF"));
        jPanel.setBounds(50, 100, 50, 50);

        //imagem
        JLabel image2 = loadImagem("C:\\\\Users\\\\ygord\\\\OneDrive\\\\Documentos\\\\ProjetoJava\\\\bankTestes\\\\Screen\\\\src\\\\subaru.jpg", 35, 35);
        if (image2 != null) {
            image2.setAlignmentX(Component.CENTER_ALIGNMENT);
            jPanel.add(image2);
        }


        // Campo nome
        GhostText nome = new GhostText("Digite seu nome completo");
        nome.setPreferredSize(new Dimension(220, 40));
        nome.setMaximumSize(new Dimension(220, 40));
        nome.setAlignmentX(Component.CENTER_ALIGNMENT);
        nome.setBorder(BorderFactory.createTitledBorder("Nome completo"));
        nome.setBackground(Color.decode("#E0BBE4"));

        //campo data
        GhostText idade = new GhostText("Ano/Mes/Dia");
        idade.setPreferredSize(new Dimension(220, 40));
        idade.setMaximumSize(new Dimension(220, 40));
        idade.setAlignmentX(Component.CENTER_ALIGNMENT);
        idade.setBorder(BorderFactory.createTitledBorder("Data de Nascimento"));
        idade.setBackground(Color.decode("#E0BBE4"));

        //campo CPF
        GhostText cpf = new GhostText("Digite seu CPF com pontos");
        cpf.setPreferredSize(new Dimension(220, 40));
        cpf.setMaximumSize(new Dimension(220, 40));
        cpf.setAlignmentX(Component.CENTER_ALIGNMENT);
        cpf.setBorder(BorderFactory.createTitledBorder("CPF"));
        cpf.setBackground(Color.decode("#E0BBE4"));

        //campo email
        GhostText email = new GhostText("seuemail@gmail.com");
        email.setPreferredSize(new Dimension(220, 40));
        email.setMaximumSize(new Dimension(220, 40));
        email.setAlignmentX(Component.CENTER_ALIGNMENT);
        email.setBorder(BorderFactory.createTitledBorder("E-mail"));
        email.setBackground(Color.decode("#E0BBE4"));


        // Campo senha
        JPasswordField senha = new JPasswordField();
        senha.setPreferredSize(new Dimension(220, 40));
        senha.setMaximumSize(new Dimension(220, 40));
        senha.setAlignmentX(Component.CENTER_ALIGNMENT);
        senha.setBorder(BorderFactory.createTitledBorder("Senha"));
        senha.setBackground(Color.decode("#E0BBE4"));


        // BotÃ£o login

        JButton registerButton = new JButton("Cadastrar");
        registerButton.setMaximumSize(new Dimension(90, 50));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setBounds(100, 100, 200, 200);

        JButton loginButton = new JButton("Login");
        loginButton.setMaximumSize(new Dimension(80, 40));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setBounds(100, 150, 20, 20);


        add(jPanel, BorderLayout.CENTER);
        jPanel.add(Box.createVerticalStrut(20));
        jPanel.add(nome);
        jPanel.add(Box.createVerticalStrut(10));
        jPanel.add(idade);
        jPanel.add(Box.createVerticalStrut(15));
        jPanel.add(cpf);
        jPanel.add(Box.createVerticalStrut(25));
        jPanel.add(email);
        jPanel.add(Box.createVerticalStrut(30));
        jPanel.add(senha);

        jPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        jPanel.add(registerButton);
        jPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        jPanel.add(loginButton);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        // Ação do botão cadastrar
        registerButton.addActionListener((ActionEvent e) -> {
            String nomeCompleto = nome.getText();
            String dataNascimento = idade.getText();
            String cpfCompleto = cpf.getText();
            String emailCompleto = email.getText();
            String senhaCompleta = new String(senha.getPassword());
            String numeroConta = "C" + (100000 + new Random().nextInt(900000));


        

        try (Connection conn = Conexao.conectar()) {
            String sql = "INSERT INTO clientes (nomeCompleto, dataNascimento, cpfCompleto, emailCompleto, senhaCompleta, numero_Conta) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nomeCompleto);
            stmt.setString(2, dataNascimento);
            stmt.setString(3, cpfCompleto);
            stmt.setString(4, emailCompleto);
            stmt.setString(5, senhaCompleta);
            stmt.setString(6, numeroConta);
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
            new Screen();
            dispose();
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar.");
        }
    

        

        });

        // Ação do botão login
        // Adicionando ação ao botão de login
        loginButton.addActionListener((ActionEvent e) -> {
                    new Screen();
                    dispose();

                });

    }

        public static JLabel loadImagem(String path, int largura, int altura) {
        try{
            BufferedImage original2 = ImageIO.read(new File(path));
            Image scaled = original2.getScaledInstance(largura, altura, Image.SCALE_SMOOTH);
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
