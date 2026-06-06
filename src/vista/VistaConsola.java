package vista;

import modelo.Casilla;
import modelo.Jugador;
import modelo.Tablero;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase encargada de mostrar información en consola y leer datos del usuario.
 *
 * Esta clase representa la Vista dentro del patrón MVC.
 * No contiene lógica principal del juego, solo se encarga de la interacción
 * con el usuario.
 */
public class VistaConsola {

    private final Scanner scanner;

    /**
     * Constructor de la vista de consola.
     */
    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Muestra el menú principal del juego.
     */
    public void mostrarMenuPrincipal() {
        System.out.println();
        System.out.println("====================================");
        System.out.println("        BUSCAMINAS POO - CONSOLA     ");
        System.out.println("====================================");
        System.out.println("1. Nueva partida");
        System.out.println("2. Cargar partida");
        System.out.println("3. Salir");
        System.out.println("====================================");
    }

    /**
     * Muestra el menú de acciones durante la partida.
     */
    public void mostrarMenuAcciones() {
        System.out.println();
        System.out.println("--------------- ACCIONES ---------------");
        System.out.println("R coordenada  -> Revelar casilla");
        System.out.println("M coordenada  -> Marcar o desmarcar casilla");
        System.out.println("G             -> Guardar partida");
        System.out.println("S             -> Salir al menú principal");
        System.out.println("----------------------------------------");
        System.out.println("Ejemplos: R A5 | M B10 | G | S");
    }

    /**
     * Lee un número entero ingresado por el usuario.
     *
     * @param mensaje mensaje que se muestra antes de leer.
     * @return número entero ingresado.
     */
    public int leerEntero(String mensaje) {
        System.out.print(mensaje);

        try {
            int numero = scanner.nextInt();
            scanner.nextLine();
            return numero;
        } catch (InputMismatchException e) {
            throw e;
        }
    }

    /**
     * Lee texto ingresado por el usuario.
     *
     * @param mensaje mensaje que se muestra antes de leer.
     * @return texto ingresado.
     */
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    /**
     * Limpia la entrada del Scanner cuando ocurre un error de lectura.
     */
    public void limpiarEntrada() {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    /**
     * Muestra el tablero actual del juego.
     *
     * @param tablero tablero que se desea mostrar.
     */
    public void mostrarTablero(Tablero tablero) {
        if (tablero == null) {
            mostrarError("No existe un tablero para mostrar.");
            return;
        }

        System.out.println();
        System.out.println("============== TABLERO ==============");
        System.out.print("    ");

        for (int columna = 1; columna <= tablero.getColumnas(); columna++) {
            if (columna < 10) {
                System.out.print(" " + columna + " ");
            } else {
                System.out.print(columna + " ");
            }
        }

        System.out.println();

        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            char letraFila = (char) ('A' + fila);
            System.out.print(" " + letraFila + "  ");

            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Casilla casilla = tablero.obtenerCasilla(fila, columna);
                System.out.print(" " + casilla.obtenerSimboloVisible() + " ");
            }

            System.out.println();
        }

        System.out.println("=====================================");
        System.out.println("Leyenda: # = cubierta | M = marcada | X = mina | V = vacía");
    }

    /**
     * Muestra los datos principales de la partida.
     *
     * @param jugador jugador actual.
     * @param tablero tablero actual.
     */
    public void mostrarDatosPartida(Jugador jugador, Tablero tablero) {
        if (jugador == null || tablero == null) {
            return;
        }

        System.out.println();
        System.out.println("------------- DATOS PARTIDA -------------");
        System.out.println("Jugador: " + jugador.getNombre());
        System.out.println("Movimientos: " + jugador.getMovimientos());
        System.out.println("Minas totales: " + tablero.getTotalMinas());
        System.out.println("Casillas marcadas: " + tablero.contarCasillasMarcadas());
        System.out.println("Casillas restantes para ganar: " + tablero.getCasillasRestantesParaGanar());
        System.out.println("-----------------------------------------");
    }

    /**
     * Muestra un mensaje normal.
     *
     * @param mensaje mensaje que se desea mostrar.
     */
    public void mostrarMensaje(String mensaje) {
        System.out.println();
        System.out.println("[INFO] " + mensaje);
    }

    /**
     * Muestra un mensaje de error.
     *
     * @param mensaje mensaje de error.
     */
    public void mostrarError(String mensaje) {
        System.out.println();
        System.out.println("[ERROR] " + mensaje);
    }

    /**
     * Muestra mensaje de victoria.
     *
     * @param jugador jugador que ganó.
     */
    public void mostrarVictoria(Jugador jugador) {
        System.out.println();
        System.out.println("====================================");
        System.out.println("              VICTORIA              ");
        System.out.println("====================================");

        if (jugador != null) {
            jugador.registrarVictoria();
            System.out.println("Felicitaciones, " + jugador.getNombre() + ".");
            System.out.println("Ganaste la partida.");
            System.out.println("Movimientos realizados: " + jugador.getMovimientos());
        } else {
            System.out.println("Ganaste la partida.");
        }

        System.out.println("====================================");
    }

    /**
     * Muestra mensaje de derrota.
     *
     * @param jugador jugador que perdió.
     */
    public void mostrarDerrota(Jugador jugador) {
        System.out.println();
        System.out.println("====================================");
        System.out.println("              DERROTA               ");
        System.out.println("====================================");

        if (jugador != null) {
            jugador.registrarDerrota();
            System.out.println("Lo siento, " + jugador.getNombre() + ".");
            System.out.println("Descubriste una mina.");
            System.out.println("Movimientos realizados: " + jugador.getMovimientos());
        } else {
            System.out.println("Descubriste una mina.");
        }

        System.out.println("====================================");
    }

    /**
     * Pausa la consola hasta que el usuario presione Enter.
     */
    public void pausar() {
        System.out.println();
        System.out.print("Presione Enter para continuar...");
        scanner.nextLine();
    }

    /**
     * Cierra el Scanner.
     */
    public void cerrar() {
        scanner.close();
    }
}