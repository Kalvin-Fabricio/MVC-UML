public class Modelo {
    private int contador = 0;

    public int getContador() {
        return contador;
    }

    public void incrementar() {
        contador++;
    }

    public void resetar() {
        contador = 0;
    }
}