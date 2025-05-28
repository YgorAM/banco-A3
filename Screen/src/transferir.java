import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import javax.swing.border.LineBorder;

public class transferir extends JFrame {
    public transferir() {

        setTitle("Banco - Tela de Transferência");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(500, 450);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JPanel lateral = new JPanel();
        lateral.setBackground(new Color(70, 130, 180));
        lateral.setPreferredSize(new Dimension(120, getHeight()));
        lateral.setLayout(new BoxLayout(lateral, BoxLayout.Y_AXIS));
        lateral.setBounds(0, 0, 120, 450);
        add(lateral);

        JButton btnMenu = new JButton("Menu");
        JButton btnTransferir = new JButton("TRANSFERIR");
        JButton btnExtrato = new JButton("EXTRATO");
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

        btnMenu.addActionListener((ActionEvent e) -> {
            new BancoGUI();
            dispose();
        });

       btnMenu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnMenu.setBackground(new Color(120, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
               btnMenu.setBackground(new Color(70, 130, 180));
            }
        });

        btnTransferir.addActionListener((ActionEvent e) -> {
            new transferir();
            dispose();
        });

        btnTransferir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnTransferir.setBackground(new Color(120, 180, 240));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnTransferir.setBackground(new Color(70, 130, 180));
            }
        });

        

        btnExtrato.addActionListener((ActionEvent e) -> {
            new Extrato();
            dispose();
        });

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
                dispose(); // Fecha a janela
            }
        });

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
}