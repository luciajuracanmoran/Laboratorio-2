import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Controller {

    // Lista base de emojis en HEX (Unicode)
    private static final int[] BASE_EMOJIS = {
        0x1F600, // 😀
        0x1F436, // 🐶
        0x1F697, // 🚗
        0x1F3B5, // 🎵
        0x2B50,  // ⭐
        0x26BD,  // ⚽
        0x1F355, // 🍕
        0x1F4DA, // 📚
        0x1F9E9, // 🧩
        0x1F3B2, // 🎲
        0x1F308, // 🌈
        0x1F680  // 🚀
    };

    /** Crea un tablero y lo llena con cartas barajadas (pares de símbolos). */
    public Tablero crearTablero(int filas, int columnas) {
        int celdas = filas * columnas;
        if (celdas % 2 != 0) {
            throw new IllegalArgumentException("El número de celdas debe ser par.");
        }

        // Construir la lista de símbolos (duplicados) y barajarlos
        List<String> simbolosNecesarios = construirSimbolos(celdas / 2);
        Collections.shuffle(simbolosNecesarios);

        // Llenar el tablero (ArrayList<Carta>) en orden fila-major
        Tablero t = new Tablero(filas, columnas);
        for (String s : simbolosNecesarios) {
            t.agregarCarta(new Carta(s));
        }
        return t;
    }

    /** Juega dos posiciones. Devuelve true si hay match; false si no. */
    public boolean jugar(Tablero t, Jugador jugador, int x1, int y1, int x2, int y2) {
        Carta c1 = t.getCarta(x1, y1);
        Carta c2 = t.getCarta(x2, y2);

        if (c1 == c2) {
            throw new IllegalArgumentException("No puedes seleccionar la misma carta.");
        }
        if (c1.isMatched() || c2.isMatched()) {
            throw new IllegalArgumentException("Una de las cartas ya está emparejada.");
        }

        // Revelar temporalmente
        c1.setRevealed(true);
        c2.setRevealed(true);

        boolean match = c1.getSimbolo().equals(c2.getSimbolo());
        if (match) {
            c1.setMatched(true);
            c2.setMatched(true);
            jugador.anotarPunto();
        }
        return match;
    }

    /** Oculta todas las cartas reveladas que no quedaron emparejadas. */
    public void ocultarNoEmparejadas(Tablero t) {
        for (Carta c : t.getCartas()) {
            if (c.isRevealed() && !c.isMatched()) {
                c.setRevealed(false);
            }
        }
    }

    /** Devuelve true si todas las cartas ya están emparejadas. */
    public boolean juegoTerminado(Tablero t) {
        return t.todasEmparejadas();
    }

    /** Devuelve el ganador por puntos o null si empate. */
    public Jugador determinarGanador(Jugador j1, Jugador j2) {
        if (j1.getPuntos() > j2.getPuntos()) return j1;
        if (j2.getPuntos() > j1.getPuntos()) return j2;
        return null;
    }

    // ======= Helpers internos =======
    private List<String> construirSimbolos(int cantidadPares) {
        List<String> pool = new ArrayList<>();
        for (int k = 0; k < cantidadPares; k++) {
            int codePoint = BASE_EMOJIS[k % BASE_EMOJIS.length];
            String emoji = new String(Character.toChars(codePoint));
            pool.add(emoji);
            pool.add(emoji); // duplicado para formar el par
        }
        return pool;
    }
}