package controlador;

import excepciones.CasillaMarcadaException;
import excepciones.CasillaYaDescubiertaException;
import excepciones.CoordenadaInvalidaException;
import modelo.Coordenada;
import modelo.EstadoJuego;
import modelo.Jugador;
import modelo.Tablero;
import persistencia.GestorArchivo;
import vista.VistaConsola;

import java.io.IOException;
import java.io.Serializable;
import java.util.InputMismatchException;

public class JuegoController {

    private static final String RUTA_GUARDADO = "datos/partida.dat";

    private Tablero tablero;
    private Jugador jugador;
    private VistaConsola vista;
    private EstadoJuego estadoJuego;
    private GestorArchivo gestorArchivo;
    private boolean volverAlMenu;

    public JuegoController() {
        this.vista = new VistaConsola();
        this.gestorArchivo = new GestorArchivo();
        this.estadoJuego = EstadoJuego.EN_CURSO;
        this.volverAlMenu = false;
    }

    public void iniciar() {
        boolean salir = false;

        while (!salir) {
            try {
                vista.mostrarMenuPrincipal();
                int opcion = vista.leerEntero("Seleccione una opción: ");

                switch (opcion) {
                    case 1:
                        crearNuevaPartida();
                        break;

                    case 2:
                        if (cargarPartida()) {
                            jugar();
                        }
                        break;

                    case 3:
                        vista.mostrarMensaje("Gracias por jugar Buscaminas POO.");
                        salir = true;
                        break;

                    default:
                        vista.mostrarError("Opción inválida. Intente nuevamente.");
                        break;
                }

            } catch (InputMismatchException e) {
                vista.mostrarError("Debe ingresar un número válido.");
                vista.limpiarEntrada();

            } catch (Exception e) {
                vista.mostrarError("Ocurrió un error inesperado: " + e.getMessage());
            }
        }
    }

    private void crearNuevaPartida() {
        String nombreJugador = vista.leerTexto("Ingrese el nombre del jugador: ");

        if (nombreJugador == null || nombreJugador.trim().isEmpty()) {
            nombreJugador = "Jugador";
        }

        this.jugador = new Jugador(nombreJugador.trim());
        this.tablero = new Tablero();
        this.estadoJuego = EstadoJuego.EN_CURSO;
        this.volverAlMenu = false;

        vista.mostrarMensaje("Nueva partida creada correctamente.");
        jugar();
    }

    private void jugar() {
        volverAlMenu = false;

        while (estadoJuego == EstadoJuego.EN_CURSO && !volverAlMenu) {
            vista.mostrarTablero(tablero);
            vista.mostrarDatosPartida(jugador, tablero);
            vista.mostrarMenuAcciones();

            String entrada = vista.leerTexto("Ingrese una acción: ");

            try {
                procesarAccion(entrada);
                verificarVictoria();

            } catch (CoordenadaInvalidaException e) {
                vista.mostrarError(e.getMessage());

            } catch (CasillaYaDescubiertaException e) {
                vista.mostrarError(e.getMessage());

            } catch (CasillaMarcadaException e) {
                vista.mostrarError(e.getMessage());

            } catch (ArrayIndexOutOfBoundsException e) {
                vista.mostrarError("La coordenada está fuera del tablero.");

            } catch (Exception e) {
                vista.mostrarError("Error durante el turno: " + e.getMessage());
            }
        }

        finalizarPartida();
    }

    private void procesarAccion(String entrada)
            throws CoordenadaInvalidaException,
            CasillaYaDescubiertaException,
            CasillaMarcadaException {

        if (entrada == null || entrada.trim().isEmpty()) {
            throw new CoordenadaInvalidaException("Debe ingresar una acción válida.");
        }

        String[] partes = entrada.trim().toUpperCase().split("\\s+");
        String accion = partes[0];

        switch (accion) {
            case "R":
                revelarCasilla(partes);
                break;

            case "M":
                marcarCasilla(partes);
                break;

            case "G":
                guardarPartida();
                break;

            case "S":
                volverAlMenu = true;
                vista.mostrarMensaje("Regresando al menú principal...");
                break;

            default:
                vista.mostrarError("Acción no reconocida. Use R, M, G o S.");
                break;
        }
    }

    private void revelarCasilla(String[] partes)
            throws CoordenadaInvalidaException,
            CasillaYaDescubiertaException,
            CasillaMarcadaException {

        if (partes.length < 2) {
            throw new CoordenadaInvalidaException("Debe ingresar una coordenada. Ejemplo: R A5");
        }

        Coordenada coordenada = Coordenada.desdeTexto(partes[1]);

        boolean encontroMina = tablero.revelarCasilla(coordenada);
        jugador.aumentarMovimientos();

        if (encontroMina) {
            estadoJuego = EstadoJuego.DERROTA;
            tablero.revelarTodasLasCasillas();
        }
    }

    private void marcarCasilla(String[] partes)
            throws CoordenadaInvalidaException,
            CasillaYaDescubiertaException {

        if (partes.length < 2) {
            throw new CoordenadaInvalidaException("Debe ingresar una coordenada. Ejemplo: M B7");
        }

        Coordenada coordenada = Coordenada.desdeTexto(partes[1]);
        tablero.marcarCasilla(coordenada);

        vista.mostrarMensaje("La casilla fue marcada o desmarcada correctamente.");
    }

    private void verificarVictoria() {
        if (tablero != null && tablero.verificarVictoria()) {
            estadoJuego = EstadoJuego.VICTORIA;
            tablero.revelarTodasLasCasillas();
        }
    }

    public void guardarPartida() {
        if (tablero == null || jugador == null) {
            vista.mostrarError("No existe una partida activa para guardar.");
            return;
        }

        if (estadoJuego != EstadoJuego.EN_CURSO) {
            vista.mostrarError("No se puede guardar una partida finalizada.");
            return;
        }

        PartidaGuardada partidaGuardada = new PartidaGuardada(tablero, jugador, estadoJuego);

        try {
            gestorArchivo.guardar(partidaGuardada, RUTA_GUARDADO);
            vista.mostrarMensaje("Partida guardada correctamente en: " + RUTA_GUARDADO);

        } catch (IOException e) {
            vista.mostrarError("No se pudo guardar la partida: " + e.getMessage());
        }
    }

    public boolean cargarPartida() {
        try {
            Object objeto = gestorArchivo.cargar(RUTA_GUARDADO);

            if (!(objeto instanceof PartidaGuardada)) {
                vista.mostrarError("El archivo no contiene una partida válida.");
                return false;
            }

            PartidaGuardada partidaGuardada = (PartidaGuardada) objeto;

            this.tablero = partidaGuardada.getTablero();
            this.jugador = partidaGuardada.getJugador();
            this.estadoJuego = partidaGuardada.getEstadoJuego();

            vista.mostrarMensaje("Partida cargada correctamente.");
            return true;

        } catch (IOException e) {
            vista.mostrarError("No se pudo cargar la partida. Verifique si existe un archivo guardado.");

        } catch (ClassNotFoundException e) {
            vista.mostrarError("El archivo guardado no es compatible con esta versión del juego.");
        }

        return false;
    }

    private void finalizarPartida() {
        if (volverAlMenu) {
            return;
        }

        if (estadoJuego == EstadoJuego.VICTORIA) {
            vista.mostrarTablero(tablero);
            vista.mostrarVictoria(jugador);
        }

        if (estadoJuego == EstadoJuego.DERROTA) {
            vista.mostrarTablero(tablero);
            vista.mostrarDerrota(jugador);
        }
    }

    private static class PartidaGuardada implements Serializable {

        private static final long serialVersionUID = 1L;

        private final Tablero tablero;
        private final Jugador jugador;
        private final EstadoJuego estadoJuego;

        public PartidaGuardada(Tablero tablero, Jugador jugador, EstadoJuego estadoJuego) {
            this.tablero = tablero;
            this.jugador = jugador;
            this.estadoJuego = estadoJuego;
        }

        public Tablero getTablero() {
            return tablero;
        }

        public Jugador getJugador() {
            return jugador;
        }

        public EstadoJuego getEstadoJuego() {
            return estadoJuego;
        }
    }
}