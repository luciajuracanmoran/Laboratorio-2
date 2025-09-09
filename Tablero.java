import java.util.ArrayList;

public class Tablero {
    private final int filas;
    private final int columnas;
    private final ArrayList<Carta> cartas; // inicia con n=0

    public Tablero(int filas, int columnas) {
        if (filas < 2 || columnas < 2) {
            throw new IllegalArgumentException("Filas y columnas deben ser >= 2.");
        }
        this.filas = filas;
        this.columnas = columnas;
        this.cartas = new ArrayList<>();
    }

    public int getFilas() { return filas; }
    public int getColumnas() { return columnas; }
    public ArrayList<Carta> getCartas() { return cartas; }

    public void agregarCarta(Carta c) {
        if (c == null) throw new IllegalArgumentException("Carta nula.");
        cartas.add(c);
    }

    public Carta getCarta(int x, int y) {
        if (x < 0 || x >= filas || y < 0 || y >= columnas) {
            throw new IllegalArgumentException("Coordenadas fuera de rango.");
        }
        int index = x * columnas + y;
        return cartas.get(index);
    }

    public boolean todasEmparejadas() {
        for (Carta c : cartas) {
            if (!c.isMatched()) return false;
        }
        return true;
    }

    public String renderComoTexto() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < filas; i++) {
            sb.append("x=").append(i).append(" ");
            for (int j = 0; j < columnas; j++) {
                sb.append(getCarta(i, j).render()).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
