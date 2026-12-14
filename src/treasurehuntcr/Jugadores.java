
package treasurehuntcr;

import java.util.Scanner;

public class Jugadores {

    private Scanner teclado;
    private Jugador[] jugadores = new Jugador[20];
    private int cantidadJugadores = 0;
    private int siguienteCodigo = 1;

    // Constructor
    public Jugadores(Scanner teclado) {
        this.teclado = teclado;
    }

    // Registrar jugadores
    public void registrarJugadores() {

        if (cantidadJugadores == 20) {
            System.out.println("No se pueden registrar mas jugadores.");
            return;
        }

        System.out.print("Ingrese el alias del jugador: ");
        String alias = teclado.nextLine().trim();

        if (alias.isEmpty()) {
            System.out.println("El alias no puede estar vacio.");
            return;
        }

        if (buscarPosicion(alias) != -1) {
            System.out.println("Ese alias ya esta registrado.");
            return;
        }

        Jugador nuevo = new Jugador(siguienteCodigo, alias);

        jugadores[cantidadJugadores] = nuevo;
        cantidadJugadores++;
        siguienteCodigo++;

        System.out.println("Jugador registrado correctamente.");
        System.out.println("Codigo asignado: " + nuevo.getCodigo());
    }

    // Listar jugadores
    public void listarJugadores() {

        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados.");
            return;
        }

        for (int i = 0; i < cantidadJugadores; i++) {
            mostrarDatosJugador(i);
        }
    }

    // Buscar jugador y gestionar sus datos
    public void buscarJugador() {

        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados.");
            return;
        }

        System.out.print("Ingrese el alias del jugador: ");
        String alias = teclado.nextLine().trim();

        int posicion = buscarPosicion(alias);

        if (posicion == -1) {
            System.out.println("No se encontro ningun jugador.");
            return;
        }

        System.out.println("\nJugador encontrado.");
        mostrarDatosJugador(posicion);

        int opcion;

        do {
            System.out.println("\n--- Gestion del jugador ---");
            System.out.println("1. Modificar alias");
            System.out.println("2. Eliminar jugador");
            System.out.println("3. Ver estadisticas");
            System.out.println("4. Volver");
            System.out.print("Seleccione una opcion: ");

            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine();
            } else {
                teclado.nextLine();
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    modificarJugador();
                    break;

                case 2:
                    eliminarJugador();
                    opcion = 4;
                    break;

                case 3:
                    verEstadisticas();
                    break;

                case 4:
                    System.out.println("Regresando al menu principal.");
                    break;

                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

        } while (opcion != 4);
    }

    // Modificar alias
    public void modificarJugador() {

        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados.");
            return;
        }

        System.out.print("Ingrese el alias del jugador que desea modificar: ");
        String aliasActual = teclado.nextLine().trim();

        int posicion = buscarPosicion(aliasActual);

        if (posicion == -1) {
            System.out.println("No se encontro el jugador.");
            return;
        }

        System.out.print("Ingrese el nuevo alias: ");
        String nuevoAlias = teclado.nextLine().trim();

        if (nuevoAlias.isEmpty()) {
            System.out.println("El alias no puede estar vacio.");
            return;
        }

        for (int i = 0; i < cantidadJugadores; i++) {

            if (i != posicion &&
                jugadores[i].getAlias().equalsIgnoreCase(nuevoAlias)) {

                System.out.println("Ese alias ya pertenece a otro jugador.");
                return;
            }
        }

        jugadores[posicion].setAlias(nuevoAlias);

        System.out.println("Alias modificado correctamente.");
    }

    // Eliminar jugador
    public void eliminarJugador() {

        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados.");
            return;
        }

        System.out.print("Ingrese el alias del jugador que desea eliminar: ");
        String alias = teclado.nextLine().trim();

        int posicion = buscarPosicion(alias);

        if (posicion == -1) {
            System.out.println("No se encontro el jugador.");
            return;
        }

        for (int i = posicion; i < cantidadJugadores - 1; i++) {
            jugadores[i] = jugadores[i + 1];
        }

        jugadores[cantidadJugadores - 1] = null;
        cantidadJugadores--;

        System.out.println("Jugador eliminado correctamente.");
    }

    // Consultar estadisticas
    public void verEstadisticas() {

        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados.");
            return;
        }

        System.out.print("Ingrese el alias del jugador: ");
        String alias = teclado.nextLine().trim();

        int posicion = buscarPosicion(alias);

        if (posicion == -1) {
            System.out.println("No se encontro el jugador.");
            return;
        }

        System.out.println("\nEstadisticas del jugador:");
        mostrarDatosJugador(posicion);
    }

    // Busqueda lineal
    private int buscarPosicion(String alias) {

        for (int i = 0; i < cantidadJugadores; i++) {

            if (jugadores[i].getAlias().equalsIgnoreCase(alias)) {
                return i;
            }
        }

        return -1;
    }

    // Mostrar datos
    private void mostrarDatosJugador(int posicion) {

        System.out.println("Codigo: " + jugadores[posicion].getCodigo());
        System.out.println("Alias: " + jugadores[posicion].getAlias());
        System.out.println("Partidas jugadas: " +
                jugadores[posicion].getPartidasJugadas());
        System.out.println("Victorias: " +
                jugadores[posicion].getVictorias());
        System.out.println("Mejor puntaje: " +
                jugadores[posicion].getMejorPuntaje());
        System.out.println("---------------------------");
    }

    // Mostrar ranking
    public void mostrarRanking() {

        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados.");
            return;
        }

        Jugador[] ranking = new Jugador[cantidadJugadores];

        for (int i = 0; i < cantidadJugadores; i++) {
            ranking[i] = jugadores[i];
        }

        // Ordenamiento burbuja
        for (int i = 0; i < cantidadJugadores - 1; i++) {

            for (int j = 0; j < cantidadJugadores - 1 - i; j++) {

                if (ranking[j].getMejorPuntaje()
                        < ranking[j + 1].getMejorPuntaje()) {

                    Jugador temporal = ranking[j];
                    ranking[j] = ranking[j + 1];
                    ranking[j + 1] = temporal;
                }
            }
        }

        System.out.println("\n========== RANKING ==========");

        for (int i = 0; i < cantidadJugadores; i++) {

            System.out.println("Posicion: " + (i + 1));
            System.out.println("Jugador: " + ranking[i].getAlias());
            System.out.println("Mejor puntaje: " +
                    ranking[i].getMejorPuntaje());
            System.out.println("---------------------------");
        }
    }

    // Seleccionar jugador para iniciar partida
    public Jugador seleccionarJugador() {

        if (cantidadJugadores == 0) {
            System.out.println("No hay jugadores registrados.");
            return null;
        }

        System.out.println("\n--- Jugadores disponibles ---");

        for (int i = 0; i < cantidadJugadores; i++) {
            System.out.println(
                    jugadores[i].getCodigo() + ". " +
                    jugadores[i].getAlias()
            );
        }

        System.out.print("Ingrese el alias del jugador: ");
        String alias = teclado.nextLine().trim();

        int posicion = buscarPosicion(alias);

        if (posicion == -1) {
            System.out.println("Jugador no encontrado.");
            return null;
        }

        return jugadores[posicion];
    }
}
