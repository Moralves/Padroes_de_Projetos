package singleton;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main extends JFrame {

    // Guarda as janelas abertas para atualizar todas quando a fila mudar
    private static List<Main> telasAbertas = new ArrayList<>();

    private String nomeComputador;
    private FilaImpressao fila;

    private JTextField campoDocumento;
    private JTextArea areaFila;

    public Main(String nomeComputador, int x, int y) {
        this.nomeComputador = nomeComputador;

        // Pega a instância única do Singleton (não é possível dar "new FilaImpressao()")
        this.fila = FilaImpressao.getInstance();

        setTitle(nomeComputador);
        setSize(410, 360);
        setLocation(x, y);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        // Topo: mostra o endereço da instância na memória e o campo para enviar documento
        JPanel painelTopo = new JPanel(new GridLayout(2, 1, 5, 5));
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JLabel labelInstancia = new JLabel("Instância: " + fila);
        painelTopo.add(labelInstancia);

        JPanel painelEnvio = new JPanel(new BorderLayout(5, 0));
        campoDocumento = new JTextField();
        JButton botaoEnviar = new JButton("Enviar");
        painelEnvio.add(campoDocumento, BorderLayout.CENTER);
        painelEnvio.add(botaoEnviar, BorderLayout.EAST);
        painelTopo.add(painelEnvio);

        add(painelTopo, BorderLayout.NORTH);

        // Centro: mostra a fila única de impressão
        areaFila = new JTextArea();
        areaFila.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaFila);
        scroll.setBorder(BorderFactory.createTitledBorder("Fila de Impressão"));
        add(scroll, BorderLayout.CENTER);

        // Rodapé: botões de imprimir e testar o Singleton
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        JButton botaoImprimir = new JButton("Imprimir próximo");
        JButton botaoTestar = new JButton("Testar (f1 == f2)");
        painelBotoes.add(botaoImprimir);
        painelBotoes.add(botaoTestar);
        add(painelBotoes, BorderLayout.SOUTH);

        // Ações dos botões
        botaoEnviar.addActionListener(e -> enviarDocumento());
        campoDocumento.addActionListener(e -> enviarDocumento());
        botaoImprimir.addActionListener(e -> imprimirDocumento());
        botaoTestar.addActionListener(e -> testarInstancia());

        telasAbertas.add(this);
        atualizarLista();
    }

    private void enviarDocumento() {
        String texto = campoDocumento.getText().trim();
        if (texto.isEmpty()) {
            return;
        }

        fila.adicionar("[" + nomeComputador + "] " + texto);
        campoDocumento.setText("");
        atualizarTodasAsTelas();
    }

    private void imprimirDocumento() {
        String impresso = fila.imprimirProximo();
        if (impresso == null) {
            JOptionPane.showMessageDialog(this, "A fila está vazia.");
        } else {
            JOptionPane.showMessageDialog(this, "Imprimindo: " + impresso);
            atualizarTodasAsTelas();
        }
    }

    private void testarInstancia() {
        FilaImpressao f1 = FilaImpressao.getInstance();
        FilaImpressao f2 = FilaImpressao.getInstance();

        String mensagem = "f1: " + f1
                + "\nf2: " + f2
                + "\n\nf1 == f2 ? " + (f1 == f2);

        JOptionPane.showMessageDialog(this, mensagem, "Teste Singleton", JOptionPane.INFORMATION_MESSAGE);
    }

    private void atualizarLista() {
        List<String> docs = fila.getDocumentos();
        if (docs.isEmpty()) {
            areaFila.setText("(Fila vazia)");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < docs.size(); i++) {
            sb.append(i + 1).append(". ").append(docs.get(i)).append("\n");
        }
        areaFila.setText(sb.toString());
    }

    private static void atualizarTodasAsTelas() {
        for (Main tela : telasAbertas) {
            tela.atualizarLista();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Main("Computador 1", 150, 180).setVisible(true);
            new Main("Computador 2", 580, 180).setVisible(true);
        });
    }
}
