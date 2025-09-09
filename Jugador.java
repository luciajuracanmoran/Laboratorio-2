public class Jugador {
    private int puntos;
    private int juegosGanados;

    public Jugador() {
        this.puntos = 0;
        this.juegosGanados = 0;
    }

    public int getPuntos() { return puntos; }
    public int getJuegosGanados() { return juegosGanados; }

    public void anotarPunto() { puntos++; }
    public void registrarJuegoGanado() { juegosGanados++; }
    public void resetPuntos() { puntos = 0; }
}
