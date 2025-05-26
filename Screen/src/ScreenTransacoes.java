//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao
//Testes de Historico de Transacao



import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ScreenTransacoes extends JFrame {
    private JTextArea textArea;
    private JTextField campoConta;
    private BancoDAO bancoDAO;

    public ScreenTransacoes() {
        super("Histórico de Transações");

        bancoDAO = new BancoDAO();

        setLayout(new BorderLayout());

        JPanel painelTopo = new JPanel(new FlowLayout());
        painelTopo.add(new JLabel("Conta:"));
        campoConta = new JTextField(10);
        JButton btnBuscar = new JButton("Buscar");
        painelTopo.add(campoConta);
        painelTopo.add(btnBuscar);

        add(painelTopo, BorderLayout.NORTH);

        textArea = new JTextArea();
        textArea.setEditable(false);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String numeroConta = campoConta.getText();
                if (numeroConta.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Digite o número da conta.");
                    return;
                }

                List<Transacao> historico = bancoDAO.obterHistorico(numeroConta);
                StringBuilder sb = new StringBuilder();
                for (Transacao t : historico) {
                    sb.append(t.toString()).append("\n");
                }

                textArea.setText(sb.toString());
            }
        });

        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new ScreenTransacoes();
    }
}
