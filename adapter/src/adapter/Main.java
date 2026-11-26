package adapter;

import javax.swing.*;
import java.awt.*;

// Cliente: só conhece a interface Pagamento, sem depender diretamente do GatewayAntigo
public class Main extends JFrame {

    private final Pagamento processador;
    private JTextField campoValor;
    private JTextArea areaLog;

    public Main() {
        // O cliente recebe o Adaptador tratando-o como um Pagamento comum
        this.processador = new AdaptadorGateway(new GatewayAntigo());

        setTitle("Padrão Adapter - Pagamento");
        setSize(470, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 10));
        painelTopo.add(new JLabel("Valor em Reais (R$):"));
        campoValor = new JTextField("49.90", 10);
        JButton botaoPagar = new JButton("Pagar via Adapter");
        painelTopo.add(campoValor);
        painelTopo.add(botaoPagar);
        add(painelTopo, BorderLayout.NORTH);

        areaLog = new JTextArea();
        areaLog.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaLog);
        scroll.setBorder(BorderFactory.createTitledBorder("Fluxo da Adaptação"));
        add(scroll, BorderLayout.CENTER);

        JButton botaoLimpar = new JButton("Limpar");
        JPanel painelSul = new JPanel();
        painelSul.add(botaoLimpar);
        add(painelSul, BorderLayout.SOUTH);

        botaoPagar.addActionListener(e -> processarPagamento());
        campoValor.addActionListener(e -> processarPagamento());
        botaoLimpar.addActionListener(e -> areaLog.setText(""));
    }

    private void processarPagamento() {
        try {
            double valor = Double.parseDouble(campoValor.getText().trim().replace(",", "."));
            if (valor <= 0) {
                JOptionPane.showMessageDialog(this, "Informe um valor maior que zero.");
                return;
            }

            // O cliente chama apenas pagar(double), sem saber do GatewayAntigo
            String resposta = processador.pagar(valor);

            areaLog.append("1. Cliente chamou: Pagamento.pagar(" + String.format("%.2f", valor) + ")\n");
            areaLog.append("2. AdaptadorGateway converteu R$ -> centavos e chamou GatewayAntigo\n");
            areaLog.append("3. Resposta: " + resposta + "\n\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Digite um número válido (ex: 49.90).");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
