package iterator;

import javax.swing.*;
import java.awt.*;

// Cliente: percorre coleções com estruturas diferentes (ArrayList e String[]) usando o MESMO Iterador
public class Main extends JFrame {

    private final ColecaoCardapio lanchonete = new CardapioLanchonete();
    private final ColecaoCardapio restaurante = new CardapioRestaurante();

    private ColecaoCardapio colecaoAtual;
    private Iterador<String> iteradorAtual;

    private JLabel labelColecao;
    private JTextArea areaSaida;

    public Main() {
        setTitle("Padrão Iterator - Cardápios");
        setSize(490, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel painelTopo = new JPanel(new GridLayout(2, 1, 5, 5));
        painelTopo.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JPanel botoesEscolha = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        JButton btnLanchonete = new JButton("Lanchonete (ArrayList)");
        JButton btnRestaurante = new JButton("Restaurante (String[])");
        botoesEscolha.add(btnLanchonete);
        botoesEscolha.add(btnRestaurante);

        labelColecao = new JLabel("", SwingConstants.CENTER);
        painelTopo.add(botoesEscolha);
        painelTopo.add(labelColecao);
        add(painelTopo, BorderLayout.NORTH);

        areaSaida = new JTextArea();
        areaSaida.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaSaida);
        scroll.setBorder(BorderFactory.createTitledBorder("Itens percorridos via Iterador"));
        add(scroll, BorderLayout.CENTER);

        JPanel painelSul = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 8));
        JButton btnProximo = new JButton("Próximo (proximo())");
        JButton btnListarTudo = new JButton("Listar tudo (while)");
        JButton btnReiniciar = new JButton("Reiniciar");
        painelSul.add(btnProximo);
        painelSul.add(btnListarTudo);
        painelSul.add(btnReiniciar);
        add(painelSul, BorderLayout.SOUTH);

        btnLanchonete.addActionListener(e -> selecionarColecao(lanchonete));
        btnRestaurante.addActionListener(e -> selecionarColecao(restaurante));
        btnProximo.addActionListener(e -> mostrarProximo());
        btnListarTudo.addActionListener(e -> listarTodos());
        btnReiniciar.addActionListener(e -> selecionarColecao(colecaoAtual));

        selecionarColecao(lanchonete);
    }

    private void selecionarColecao(ColecaoCardapio colecao) {
        this.colecaoAtual = colecao;
        this.iteradorAtual = colecao.criarIterador();
        labelColecao.setText("Coleção atual: " + colecao.getNome());
        areaSaida.setText("");
    }

    private void mostrarProximo() {
        if (iteradorAtual.temProximo()) {
            areaSaida.append("• " + iteradorAtual.proximo() + "\n");
        } else {
            JOptionPane.showMessageDialog(this, "Fim da coleção! temProximo() retornou false.");
        }
    }

    // Repare: o mesmo código percorre tanto ArrayList quanto String[] sem saber qual é qual
    private void listarTodos() {
        Iterador<String> it = colecaoAtual.criarIterador();
        areaSaida.setText("--- Percorrendo " + colecaoAtual.getNome() + " ---\n");
        while (it.temProximo()) {
            areaSaida.append("• " + it.proximo() + "\n");
        }
        iteradorAtual = it;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
