import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Controlador {
    private final Modelo modelo;
    private final Visualizacao visualizacao;

    public Controlador(Modelo modelo, Visualizacao visualizacao) {
        this.modelo = modelo;
        this.visualizacao = visualizacao;

        this.visualizacao.addAcaoClique(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modelo.incrementar();
                visualizacao.setContador(modelo.getContador());
            }
        });

        this.visualizacao.addAcaoReset(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                modelo.resetar();
                visualizacao.setContador(modelo.getContador());
            }
        });
    }
}
