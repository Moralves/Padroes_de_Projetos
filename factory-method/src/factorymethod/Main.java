package factorymethod;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private JTextField campoCarga;
    private JTextArea areaLog;

    public Main() {
        setTitle("Padrão Factory Method - Logística");
        setSize(480, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel painelTopo = new JPanel(new GridLayout(2, 1, 5, 6));
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JPanel linhaCarga = new JPanel(new BorderLayout(6, 0));
        linhaCarga.add(new JLabel("Carga:"), BorderLayout.WEST);
        campoCarga = new JTextField("Eletrônicos");
        linhaCarga.add(campoCarga, BorderLayout.CENTER);

        JPanel linhaBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        JButton btnTerrestre = new JButton("Entrega Terrestre");
        JButton btnMaritima = new JButton("Entrega Marítima");
        linhaBotoes.add(btnTerrestre);
        linhaBotoes.add(btnMaritima);

        painelTopo.add(linhaCarga);
        painelTopo.add(linhaBotoes);
        add(painelTopo, BorderLayout.NORTH);

        areaLog = new JTextArea();
        areaLog.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaLog);
        scroll.setBorder(BorderFactory.createTitledBorder("Entregas Planejadas"));
        add(scroll, BorderLayout.CENTER);

        JButton btnLimpar = new JButton("Limpar");
        JPanel painelSul = new JPanel();
        painelSul.add(btnLimpar);
        add(painelSul, BorderLayout.SOUTH);

        // O cliente só escolhe a fábrica (Creator); não dá "new Caminhao()" nem "new Navio()"
        btnTerrestre.addActionListener(e -> executarEntrega(new LogisticaTerrestre()));
        btnMaritima.addActionListener(e -> executarEntrega(new LogisticaMaritima()));
        btnLimpar.addActionListener(e -> areaLog.setText(""));
    }

    private void executarEntrega(Logistica logistica) {
        String carga = campoCarga.getText().trim();
        if (carga.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome da carga.");
            return;
        }
        areaLog.append(logistica.planejarEntrega(carga) + "\n\n");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
