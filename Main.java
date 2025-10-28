import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Modelo modelo = new Modelo();
            Visualizacao visualizacao = new Visualizacao();
            new Controlador(modelo, visualizacao);
            visualizacao.exibir();
        });
    }
}
