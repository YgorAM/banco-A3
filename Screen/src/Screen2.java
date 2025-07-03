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
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Random;
import java.awt.event.ActionListener;
import java.util.Date;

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
        jPanel.setBackground(Color.WHITE);
        jPanel.setBounds(50, 100, 50, 50);

        //imagem
        JLabel image2 = loadImagem("C:\\\\Users\\\\ygord\\\\OneDrive\\\\Documentos\\\\ProjetoJava\\\\bankTestes\\\\Screen\\\\src\\\\banco.png", 35, 35);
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
        nome.setBackground(Color.WHITE);
        nome.setForeground(Color.BLACK);
        nome.setOpaque(true);

        //campo data
        GhostText idade = new GhostText("DD/MM/YYYY - insira as barras");
        idade.setPreferredSize(new Dimension(220, 40));
        idade.setMaximumSize(new Dimension(220, 40));
        idade.setAlignmentX(Component.CENTER_ALIGNMENT);
        idade.setBorder(BorderFactory.createTitledBorder("Data de Nascimento"));
        idade.setBackground(Color.WHITE);
        idade.setForeground(Color.BLACK);
        idade.setOpaque(true);


        

        //campo CPF
        GhostText cpf = new GhostText("Digite seu CPF sem pontos ou traços");
        cpf.setPreferredSize(new Dimension(220, 40));
        cpf.setMaximumSize(new Dimension(220, 40));
        cpf.setAlignmentX(Component.CENTER_ALIGNMENT);
        cpf.setBorder(BorderFactory.createTitledBorder("CPF"));
        cpf.setBackground(Color.WHITE);
        cpf.setForeground(Color.BLACK);
        cpf.setOpaque(true);

        //campo email
        GhostText email = new GhostText("seuemail@gmail.com");
        email.setPreferredSize(new Dimension(220, 40));
        email.setMaximumSize(new Dimension(220, 40));
        email.setAlignmentX(Component.CENTER_ALIGNMENT);
        email.setBorder(BorderFactory.createTitledBorder("E-mail"));
        email.setBackground(Color.WHITE);
        email.setForeground(Color.BLACK);
        email.setOpaque(true);



        // Campo senha
        JPasswordField senha = new JPasswordField();
        senha.setPreferredSize(new Dimension(220, 40));
        senha.setMaximumSize(new Dimension(220, 40));
        senha.setAlignmentX(Component.CENTER_ALIGNMENT);
        senha.setBorder(BorderFactory.createTitledBorder("Senha"));
        senha.setBackground(Color.WHITE);
        senha.setForeground(Color.BLACK);
        senha.setEchoChar('*');


        // BotÃ£o login

        JButton registerButton = new JButton("Cadastrar");
        registerButton.setMaximumSize(new Dimension(120, 40));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerButton.setBackground(new Color(100, 160, 220));
        registerButton.setForeground(Color.BLACK);
        registerButton.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 50), 1));
        registerButton.setFocusPainted(false);

        registerButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(120, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                registerButton.setBackground(new Color(100, 160, 220));
            }
        });


        JButton loginButton = new JButton("Login");
        loginButton.setMaximumSize(new Dimension(100, 40));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setBackground(new Color(100, 160, 220));
        loginButton.setForeground(Color.BLACK);
        loginButton.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 50), 1));
        loginButton.setFocusPainted(false);

        loginButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(120, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                loginButton.setBackground(new Color(100, 160, 220));
            }
        });


        add(jPanel, BorderLayout.CENTER);
        add(jPanel, BorderLayout.CENTER);
        jPanel.add(Box.createVerticalStrut(20));
        jPanel.add(nome);
        jPanel.add(Box.createVerticalStrut(10));
        jPanel.add(idade);
        jPanel.add(Box.createVerticalStrut(10));
        jPanel.add(cpf);
        jPanel.add(Box.createVerticalStrut(10));
        jPanel.add(email);
        jPanel.add(Box.createVerticalStrut(10));
        jPanel.add(senha);
        jPanel.add(Box.createVerticalStrut(20));
        jPanel.add(registerButton);
        jPanel.add(Box.createVerticalStrut(10));
        jPanel.add(loginButton);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
        // Ação do botão cadastrar
         registerButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            String nomeCompleto = nome.getText();
            String dataNascimentoBr = idade.getText();
            String cpfCompleto = cpf.getText();
            String emailCompleto = email.getText();
            String senhaCompleta = new String(senha.getPassword());
            String numeroConta = "C" + (100000 + new Random().nextInt(900000));


            if(nomeCompleto.isEmpty()) {
                JOptionPane.showMessageDialog(Screen2.this, "Por favor, preencha o campo NOME", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if(dataNascimentoBr.isEmpty()) {
                JOptionPane.showMessageDialog(Screen2.this, "Por favor, preencha o campo DATA DE NASCIMENTO", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(cpfCompleto.isEmpty()) {
                JOptionPane.showMessageDialog(Screen2.this, "Por favor, preencha o campo CPF", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(emailCompleto.isEmpty()) {
                JOptionPane.showMessageDialog(Screen2.this, "Por favor, preencha o campo E-MAIL", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if(senhaCompleta.isEmpty()) {
                JOptionPane.showMessageDialog(Screen2.this, "Por favor, preencha o campo SENHA", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Verificar se o CPF é válido 
            if (!cpfCompleto.matches("\\d{11}")) {
                JOptionPane.showMessageDialog(Screen2.this, "CPF inválido. Deve conter 11 dígitos.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            // Verificar se o e-mail é válido
            if (!emailCompleto.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                JOptionPane.showMessageDialog(Screen2.this, "E-mail inválido.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            
            try {
                // Converter data
                SimpleDateFormat formatoBr = new SimpleDateFormat("dd/MM/yyyy");
                formatoBr.setLenient(false);
                Date data = formatoBr.parse(dataNascimentoBr);
                
                SimpleDateFormat formatoSql = new SimpleDateFormat("yyyy-MM-dd");
                String dataNascimentoSql = formatoSql.format(data);
                // Verificar campos obrigatórios e fazer a conexão com o banco de dados
                try (Connection conn = Conexao.conectar()) {
                    String sql = "INSERT INTO clientes (nomeCompleto, dataNascimento, cpfCompleto, emailCompleto, senhaCompleta, numero_Conta) VALUES (?, ?, ?, ?, ?, ?)";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setString(1, nomeCompleto);
                    stmt.setString(2, dataNascimentoSql);
                    stmt.setString(3, cpfCompleto);
                    stmt.setString(4, emailCompleto);
                    stmt.setString(5, senhaCompleta);
                    stmt.setString(6, numeroConta);
                    stmt.executeUpdate();

                    
                    
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(Screen2.this, "Erro ao cadastrar no banco de dados.");
                }
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(Screen2.this, "Data invalida, Use o formato DD/MM/AAAA.", "Erro", JOptionPane.ERROR_MESSAGE);
            }

            try (Connection conn2 = Conexao.conectar()) {
                    String sql = "INSERT INTO contas (cpfCompleto) VALUES (?)";
                    PreparedStatement stmt = conn2.prepareStatement(sql);
                    
                    stmt.setString(1, cpfCompleto);
                    stmt.executeUpdate();
                    

                    JOptionPane.showMessageDialog(Screen2.this, "Usuario cadastrado com sucesso");
                    new Screen();
                    dispose();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(Screen2.this, "Erro ao cadastrar no banco de dados.");
                }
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
