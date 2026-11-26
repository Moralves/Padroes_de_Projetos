package templatemethod;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Main extends JFrame {

    private JCheckBox checkAcompanhamento;
    private JTextArea areaPassos;

    public Main() {
        setTitle("Padrão Template Method - Bebidas Quentes");
        setSize(470, 330);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton btnCafe = new JButton("Preparar Café");
        JButton btnCha = new JButton("Preparar Chá");
        checkAcompanhamento = new JCheckBox("Com acompanhamento (Hook)", true);

        painelTopo.add(btnCafe);
        painelTopo.add(btnCha);
        painelTopo.add(checkAcompanhamento);
        add(painelTopo, BorderLayout.NORTH);

        areaPassos = new JTextArea();
        areaPassos.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaPassos);
        scroll.setBorder(BorderFactory.createTitledBorder("Etapas executadas pelo Template Method"));
        add(scroll, BorderLayout.CENTER);

        btnCafe.addActionListener(e -> executarPreparo("Café", new Cafe(checkAcompanhamento.isSelected())));
        btnCha.addActionListener(e -> executarPreparo("Chá", new Cha(checkAcompanhamento.isSelected())));
    }

    private void executarPreparo(String nome, BebidaQuente bebida) {
        // Chama sempre o mesmo método final da classe abstrata
        List<String> passos = bebida.preparar();

        areaPassos.setText("=== Preparando " + nome + " ===\n\n");
        for (String passo : passos) {
            areaPassos.append(passo + "\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
