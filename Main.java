import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Controller controller = new Controller();

        System.out.println("=== JUEGO DE MEMORIA ===");

        // Lectura de tamaño con validaciones básicas
        System.out.print("Filas (>=2): ");
        int filas = sc.nextInt();
        System.out.print("Columnas (>=2): ");
        int columnas = sc.nextInt();

        if (filas < 2 || columnas < 2 || (filas * columnas) % 2 != 0) {
            System.out.println("Tamaño inválido: filas y columnas >= 2 y total de celdas PAR.");
            sc.close();
            return;
        }

        // Dos jugadores simples (solo contadores)
        Jugador j1 = new Jugador();
        Jugador j2 = new Jugador();

        // *** IMPORTANTE: crear el tablero desde el controller y GUARDAR el retorno
        Tablero tablero = controller.crearTablero(filas, columnas);
        int turno = 0; // 0 -> j1, 1 -> j2

        // Bucle de juego
        while (!controller.juegoTerminado(tablero)) {
            Jugador actual = (turno == 0) ? j1 : j2;

            System.out.println("\nTablero actual:");
            System.out.println(tablero.renderComoTexto());

            System.out.printf("Jugador %d elige dos posiciones\n", turno + 1);
            System.out.print("x1: "); int x1 = sc.nextInt();
            System.out.print("y1: "); int y1 = sc.nextInt();
            System.out.print("x2: "); int x2 = sc.nextInt();
            System.out.print("y2: "); int y2 = sc.nextInt();

            try {
                boolean acierto = controller.jugar(tablero, actual, x1, y1, x2, y2);

                System.out.println("\nMovimiento revelado:");
                System.out.println(tablero.renderComoTexto());

                if (acierto) {
                    System.out.println("¡Par encontrado! Mantienes el turno.");
                } else {
                    System.out.println("No coinciden. Se ocultan y cambia el turno.");
                    controller.ocultarNoEmparejadas(tablero);
                    turno = 1 - turno;
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Jugada inválida: " + e.getMessage());
                // No cambia turno; el while repite el turno actual
            }
        }

        // Fin de partida
        System.out.println("\n=== ¡TABLERO COMPLETO! ===");
        System.out.println(tablero.renderComoTexto());
        System.out.printf("Puntajes -> J1: %d | J2: %d%n", j1.getPuntos(), j2.getPuntos());
        Jugador ganador = controller.determinarGanador(j1, j2);
        if (ganador == null) System.out.println("Resultado: EMPATE");
        else System.out.println("Ganador: " + (ganador == j1 ? "Jugador 1" : "Jugador 2"));

        sc.close();
    }
}