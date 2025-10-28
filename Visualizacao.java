import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Visualizacao extends JFrame {
    private final JLabel labelTitulo = new JLabel("|--QUANTIDADE DE CLIQUES--|", SwingConstants.CENTER);
    private final JLabel labelValor = new JLabel("0", SwingConstants.CENTER);
    private final JButton botaoClique = new JButton("Clique");
    private final JButton botaoReset = new JButton("Resetar");

    public Visualizacao() {
        super("Contador de Cliques");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 220);
        setLocationRelativeTo(null);

        labelTitulo.setFont(labelTitulo.getFont().deriveFont(Font.BOLD, 18f));
        labelValor.setFont(labelValor.getFont().deriveFont(Font.BOLD, 42f));

        // Painel para os botões
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 8));
        painelBotoes.add(botaoClique);
        painelBotoes.add(botaoReset);

        // Painel principal com layout e margem
        JPanel painelPrincipal = new JPanel(new BorderLayout(8, 8));
        painelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15)); // <-- MARGEM AQUI
        painelPrincipal.add(labelTitulo, BorderLayout.NORTH);
        painelPrincipal.add(labelValor, BorderLayout.CENTER);
        painelPrincipal.add(painelBotoes, BorderLayout.SOUTH);

        // Adiciona o painel principal à janela
        add(painelPrincipal);
    }

    public void setContador(int valor) {
        labelValor.setText(String.valueOf(valor));
    }

    public void addAcaoClique(ActionListener listener) {
        botaoClique.addActionListener(listener);
    }

    public void addAcaoReset(ActionListener listener) {
        botaoReset.addActionListener(listener);
    }

    public void exibir() {
        setVisible(true);
    }
}
