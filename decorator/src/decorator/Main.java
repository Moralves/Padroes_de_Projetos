package decorator;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private Bebida pedido;
    private String cadeiaObjetos;

    private JTextArea areaResumo;

    public Main() {
        setTitle("Padrão Decorator - Cafeteria");
        setSize(490, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        JButton btnLeite = new JButton("+ Leite (R$ 2,00)");
        JButton btnChocolate = new JButton("+ Chocolate (R$ 3,00)");
        JButton btnChantilly = new JButton("+ Chantilly (R$ 2,50)");
        painelBotoes.add(btnLeite);
        painelBotoes.add(btnChocolate);
        painelBotoes.add(btnChantilly);
        add(painelBotoes, BorderLayout.NORTH);

        areaResumo = new JTextArea();
        areaResumo.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaResumo);
        scroll.setBorder(BorderFactory.createTitledBorder("Pedido Atual (Objetos Embrulhados)"));
        add(scroll, BorderLayout.CENTER);

        JButton btnReiniciar = new JButton("Reiniciar (Café Simples)");
        JPanel painelSul = new JPanel();
        painelSul.add(btnReiniciar);
        add(painelSul, BorderLayout.SOUTH);

        // Cada clique "embrulha" o objeto atual dentro de um novo Decorator em tempo de execução
        btnLeite.addActionListener(e -> {
            pedido = new Leite(pedido);
            cadeiaObjetos = "Leite( " + cadeiaObjetos + " )";
            atualizarTela();
        });

        btnChocolate.addActionListener(e -> {
            pedido = new Chocolate(pedido);
            cadeiaObjetos = "Chocolate( " + cadeiaObjetos + " )";
            atualizarTela();
        });

        btnChantilly.addActionListener(e -> {
            pedido = new Chantilly(pedido);
            cadeiaObjetos = "Chantilly( " + cadeiaObjetos + " )";
            atualizarTela();
        });

        btnReiniciar.addActionListener(e -> reiniciarPedido());

        reiniciarPedido();
    }

    private void reiniciarPedido() {
        pedido = new CafeSimples();
        cadeiaObjetos = "CafeSimples";
        atualizarTela();
    }

    private void atualizarTela() {
        areaResumo.setText(
                "Descrição:\n  " + pedido.getDescricao() + "\n\n"
                + "Preço Total:\n  R$ " + String.format("%.2f", pedido.getPreco()) + "\n\n"
                + "Composição em memória (quem embrulha quem):\n  " + cadeiaObjetos
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
