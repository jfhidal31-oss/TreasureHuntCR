
package treasurehuntcr;

import java.util.Random;
import java.util.Scanner;

public class Tablero {

    private char[][] tablero = new char[8][8];

    private final char VACIO = '.';
    private final char TESORO = 'T';
    private final char TRAMPA = 'X';
    private final char OBSTACULO = '#';
    private final char SALIDA = 'S';

    private int filaJugador;
    private int columnaJugador;

    private int vidas;
    private int tesorosEncontrados;
    private int movimientosValidos;

    private Random aleatorio = new Random();

    // Inicializar partida
    public void inicializarTablero() {

        for (int fila = 0; fila < 8; fila++) {

            for (int columna = 0; columna < 8; columna++) {

                tablero[fila][columna] = VACIO;
            }
        }

        filaJugador = 0;
        columnaJugador = 0;

        vidas = 3;
        tesorosEncontrados = 0;
        movimientosValidos = 0;

        tablero[7][7] = SALIDA;

        generarElementos();
    }

    // Generar elementos aleatorios
    public void generarElementos() {

        colocarElemento(TESORO, 5);
        colocarElemento(TRAMPA, 5);
        colocarElemento(OBSTACULO, 10);
    }

    // Colocar elementos en posiciones aleatorias
    private void colocarElemento(char elemento, int cantidad) {

        int colocados = 0;

        while (colocados < cantidad) {

            int fila = aleatorio.nextInt(8);
            int columna = aleatorio.nextInt(8);

            if ((fila == 0 && columna == 0)
                    || (fila == 7 && columna == 7)) {
                continue;
            }

            if (elemento == OBSTACULO) {

                if (fila == 0 || columna == 7) {
                    continue;
                }
            }

            if (tablero[fila][columna] == VACIO) {

                tablero[fila][columna] = elemento;
                colocados++;
            }
        }
    }

    // Mostrar tablero ocultando o revelando tesoros y trampas
    public void mostrarTablero(boolean revelar) {

        System.out.println("\n    0 1 2 3 4 5 6 7");

        for (int fila = 0; fila < 8; fila++) {

            System.out.print(fila + "   ");

            for (int columna = 0; columna < 8; columna++) {

                if (fila == filaJugador
                        && columna == columnaJugador) {

                    System.out.print("P ");

                } else if (!revelar
                        && (tablero[fila][columna] == TESORO
                        || tablero[fila][columna] == TRAMPA)) {

                    System.out.print(". ");

                } else {

                    System.out.print(tablero[fila][columna] + " ");
                }
            }

            System.out.println();
        }
    }

    // Mostrar informacion de la partida
    private void mostrarEstado() {

        System.out.println("\nVidas: " + vidas);
        System.out.println("Tesoros encontrados: "
                + tesorosEncontrados + "/5");
        System.out.println("Movimientos validos: "
                + movimientosValidos);
    }

    // Mover al jugador
    private boolean moverJugador(char movimiento) {

        int nuevaFila = filaJugador;
        int nuevaColumna = columnaJugador;

        switch (Character.toUpperCase(movimiento)) {

            case 'W':
                nuevaFila--;
                break;

            case 'S':
                nuevaFila++;
                break;

            case 'A':
                nuevaColumna--;
                break;

            case 'D':
                nuevaColumna++;
                break;

            default:
                System.out.println("Movimiento no valido.");
                return false;
        }

        // Validar limites
        if (nuevaFila < 0 || nuevaFila >= 8
                || nuevaColumna < 0 || nuevaColumna >= 8) {

            System.out.println("No puedes salir del tablero.");
            return false;
        }

        // Validar obstaculos
        if (tablero[nuevaFila][nuevaColumna] == OBSTACULO) {

            System.out.println("Celda bloqueada por un obstaculo.");
            return false;
        }

        // Registrar movimiento
        filaJugador = nuevaFila;
        columnaJugador = nuevaColumna;

        movimientosValidos++;

        // Detectar evento de la casilla
        char elemento = tablero[filaJugador][columnaJugador];

        if (elemento == TESORO) {

            tesorosEncontrados++;

            tablero[filaJugador][columnaJugador] = VACIO;

            System.out.println("¡Tesoro encontrado!");

        } else if (elemento == TRAMPA) {

            vidas--;

            tablero[filaJugador][columnaJugador] = VACIO;

            System.out.println("¡Trampa activada!");
            System.out.println("Vidas restantes: " + vidas);

        } else if (elemento == SALIDA) {

            if (tesorosEncontrados == 5) {

                System.out.println("¡Encontraste todos los tesoros!");
                return true;

            } else {

                System.out.println("Llegaste a la salida, pero "
                        + "aun faltan tesoros.");
            }
        }

        return false;
    }

    // Calcular puntaje final
    private int calcularPuntaje() {

        int puntaje = (tesorosEncontrados * 50)
                + (vidas * 25)
                - (movimientosValidos * 2);

        if (puntaje < 0) {
            puntaje = 0;
        }

        return puntaje;
    }

    // Iniciar partida
    public void iniciarPartida(Scanner teclado, Jugador jugador) {

        inicializarTablero();

        boolean gano = false;
        boolean abandonada = false;
        boolean revelar = false;

        System.out.println("\n========== NUEVA PARTIDA ==========");
        System.out.println("Jugador: " + jugador.getAlias());
        System.out.println("Controles: W, A, S, D");
        System.out.println("Presione R para mostrar u ocultar elementos.");
        System.out.println("Presione Q para abandonar la partida.");

        while (vidas > 0 && !gano && !abandonada) {

            mostrarTablero(revelar);
            mostrarEstado();

            System.out.print("\nIngrese movimiento: ");

            String entrada = teclado.nextLine().trim();

            if (entrada.equalsIgnoreCase("Q")) {

                abandonada = true;
                System.out.println("Partida abandonada.");

            } else if (entrada.equalsIgnoreCase("R")) {

                revelar = !revelar;

                if (revelar) {
                    System.out.println("Elementos revelados.");
                } else {
                    System.out.println("Elementos ocultos.");
                }

            } else if (entrada.length() != 1) {

                System.out.println("Movimiento no valido.");

            } else {

                gano = moverJugador(entrada.charAt(0));
            }
        }

        // Resultado final
        int puntajeFinal = calcularPuntaje();

        System.out.println("\n========== RESULTADO ==========");

        if (gano) {

            System.out.println("¡FELICIDADES! ¡GANASTE!");

        } else if (vidas == 0) {

            System.out.println("Te quedaste sin vidas. Partida perdida.");

        } else {

            System.out.println("La partida fue abandonada.");
        }

        System.out.println("Jugador: " + jugador.getAlias());
        System.out.println("Tesoros encontrados: " + tesorosEncontrados);
        System.out.println("Vidas restantes: " + vidas);
        System.out.println("Movimientos validos: " + movimientosValidos);
        System.out.println("Puntaje final: " + puntajeFinal);

        // Actualizar estadisticas del jugador
        jugador.actualizarEstadisticas(puntajeFinal, gano);

        System.out.println("Estadisticas actualizadas.");
    }
}
