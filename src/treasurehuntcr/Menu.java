
package treasurehuntcr;

import java.util.Scanner;

public class Menu {

    private Scanner teclado = new Scanner(System.in);

    private Jugadores jugadores = new Jugadores(teclado);

    public void menudelJuego() {

        int opcion = 0;

        do {

            System.out.println("====================================");
            System.out.println("         TREASURE HUNT CR");
            System.out.println("====================================");
            System.out.println("1. Registrar jugador");
            System.out.println("2. Listar jugadores");
            System.out.println("3. Buscar jugador");
            System.out.println("4. Iniciar partida");
            System.out.println("5. Ver ranking");
            System.out.println("6. Instrucciones del juego");
            System.out.println("7. Acerca de");
            System.out.println("8. Salir");
            System.out.println("====================================");
            System.out.print("Seleccione una opcion: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
            } else {
                teclado.next();
                opcion = -1;
            }

            teclado.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("\n--- Registrar jugador ---");
                    jugadores.registrarJugadores();
                    break;

                case 2:
                    System.out.println("\n--- Listar jugadores ---");
                    jugadores.listarJugadores();
                    break;

                case 3:
                    System.out.println("\n--- Buscar jugador ---");
                    jugadores.buscarJugador();
                    break;

                case 4:
                    System.out.println("\n--- Iniciar partida ---");

                    Jugador seleccionado = jugadores.seleccionarJugador();

                    if (seleccionado != null) {

                        Tablero tablero = new Tablero();

                        tablero.iniciarPartida(teclado, seleccionado);
                    }

                    break;

                case 5:
                    System.out.println("\n--- Ver ranking ---");
                    jugadores.mostrarRanking();
                    break;

                case 6:
                    System.out.println("\n--- Instrucciones del juego ---");
                    System.out.println("El tablero es de 8x8.");
                    System.out.println("La posicion inicial es [0][0].");
                    System.out.println("La salida se encuentra en [7][7].");
                    System.out.println("Debes encontrar los 5 tesoros y llegar a la salida.");
                    System.out.println("Tienes 3 vidas.");
                    System.out.println("Controles: W, A, S y D.");
                    System.out.println("Presione Q para abandonar la partida.");
                    break;

                case 7:
                    System.out.println("\n--- Acerca de ---");
                    System.out.println("Treasure Hunt CR");
                    System.out.println("Proyecto Programacion I");
                    System.out.println("Universidad Latina de Costa Rica");
                    break;

                case 8:
                    System.out.println("\nGracias por jugar Treasure Hunt CR.");
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("\nOpcion invalida. Intente de nuevo.");
                    break;
            }

            if (opcion != 8) {
                System.out.println("\nPresione Enter para continuar...");
                teclado.nextLine();
            }

        } while (opcion != 8);
    }
}
