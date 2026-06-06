package modelo;

import excepciones.CasillaMarcadaException;
import excepciones.CasillaYaDescubiertaException;

import java.io.Serializable;
import java.util.Random;

/**
 * Clase que representa el tablero del juego Buscaminas.
 *
 * Esta clase se encarga de:
 * - Crear el tablero 10x10.
 * - Colocar 10 minas aleatoriamente.
 * - Calcular las minas alrededor de cada casilla segura.
 * - Revelar casillas.
 * - Marcar posibles minas.
 * - Verificar si el jugador ganó.
 */
public class Tablero implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final int FILAS = 10;
    public static final int COLUMNAS = 10;
    public static final int TOTAL_MINAS = 10;

    private Casilla[][] casillas;

    /**
     * Constructor del tablero.
     * Al crear un tablero, automáticamente se inicializa el juego.
     */
    public Tablero() {
        inicializarTablero();
    }

    /**
     * Inicializa todo el tablero.
     */
    public void inicializarTablero() {
        casillas = new Casilla[FILAS][COLUMNAS];

        crearCasillasSeguras();
        colocarMinasAleatorias();
        calcularMinasAlrededor();
    }

    /**
     * Llena todo el tablero con casillas seguras.
     * Después algunas serán reemplazadas por minas.
     */
    private void crearCasillasSeguras() {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                casillas[fila][columna] = new CasillaSegura(fila, columna);
            }
        }
    }

    /**
     * Coloca las minas de forma aleatoria en el tablero.
     */
    private void colocarMinasAleatorias() {
        Random random = new Random();
        int minasColocadas = 0;

        while (minasColocadas < TOTAL_MINAS) {
            int fila = random.nextInt(FILAS);
            int columna = random.nextInt(COLUMNAS);

            if (!casillas[fila][columna].contieneMina()) {
                casillas[fila][columna] = new CasillaMina(fila, columna);
                minasColocadas++;
            }
        }
    }

    /**
     * Calcula cuántas minas existen alrededor de cada casilla segura.
     */
    private void calcularMinasAlrededor() {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {

                if (!casillas[fila][columna].contieneMina()) {
                    CasillaSegura casillaSegura = (CasillaSegura) casillas[fila][columna];
                    int minasAlrededor = contarMinasAdyacentes(fila, columna);
                    casillaSegura.setMinasAlrededor(minasAlrededor);
                }
            }
        }
    }

    /**
     * Cuenta las minas alrededor de una casilla.
     *
     * @param fila fila de la casilla.
     * @param columna columna de la casilla.
     * @return cantidad de minas cercanas.
     */
    private int contarMinasAdyacentes(int fila, int columna) {
        int contador = 0;

        for (int cambioFila = -1; cambioFila <= 1; cambioFila++) {
            for (int cambioColumna = -1; cambioColumna <= 1; cambioColumna++) {

                if (cambioFila == 0 && cambioColumna == 0) {
                    continue;
                }

                int nuevaFila = fila + cambioFila;
                int nuevaColumna = columna + cambioColumna;

                if (posicionValida(nuevaFila, nuevaColumna)
                        && casillas[nuevaFila][nuevaColumna].contieneMina()) {
                    contador++;
                }
            }
        }

        return contador;
    }

    /**
     * Revela una casilla del tablero.
     *
     * @param coordenada coordenada ingresada por el jugador.
     * @return true si la casilla revelada contiene mina, false si es segura.
     * @throws CasillaYaDescubiertaException si la casilla ya estaba descubierta.
     * @throws CasillaMarcadaException si la casilla estaba marcada.
     */
    public boolean revelarCasilla(Coordenada coordenada)
            throws CasillaYaDescubiertaException, CasillaMarcadaException {

        validarCoordenada(coordenada);

        int fila = coordenada.getFila();
        int columna = coordenada.getColumna();

        Casilla casilla = casillas[fila][columna];

        boolean encontroMina = casilla.revelar();

        if (encontroMina) {
            return true;
        }

        if (casilla instanceof CasillaSegura) {
            CasillaSegura casillaSegura = (CasillaSegura) casilla;

            if (casillaSegura.estaVacia()) {
                revelarCasillasAdyacentes(fila, columna);
            }
        }

        return false;
    }

    /**
     * Revela automáticamente las casillas cercanas cuando una casilla vacía
     * no tiene minas alrededor.
     *
     * @param fila fila inicial.
     * @param columna columna inicial.
     */
    private void revelarCasillasAdyacentes(int fila, int columna) {
        for (int cambioFila = -1; cambioFila <= 1; cambioFila++) {
            for (int cambioColumna = -1; cambioColumna <= 1; cambioColumna++) {

                if (cambioFila == 0 && cambioColumna == 0) {
                    continue;
                }

                int nuevaFila = fila + cambioFila;
                int nuevaColumna = columna + cambioColumna;

                if (!posicionValida(nuevaFila, nuevaColumna)) {
                    continue;
                }

                Casilla casillaVecina = casillas[nuevaFila][nuevaColumna];

                if (casillaVecina.contieneMina()
                        || casillaVecina.estaDescubierta()
                        || casillaVecina.estaMarcada()) {
                    continue;
                }

                try {
                    casillaVecina.revelar();

                    if (casillaVecina instanceof CasillaSegura) {
                        CasillaSegura segura = (CasillaSegura) casillaVecina;

                        if (segura.estaVacia()) {
                            revelarCasillasAdyacentes(nuevaFila, nuevaColumna);
                        }
                    }

                } catch (CasillaYaDescubiertaException | CasillaMarcadaException e) {
                    // No se hace nada porque antes ya se validó la casilla.
                }
            }
        }
    }

    /**
     * Marca o desmarca una casilla como posible mina.
     *
     * @param coordenada coordenada ingresada por el jugador.
     * @throws CasillaYaDescubiertaException si la casilla ya fue descubierta.
     */
    public void marcarCasilla(Coordenada coordenada) throws CasillaYaDescubiertaException {
        validarCoordenada(coordenada);

        int fila = coordenada.getFila();
        int columna = coordenada.getColumna();

        casillas[fila][columna].alternarMarca();
    }

    /**
     * Verifica si el jugador ganó.
     *
     * El jugador gana cuando todas las casillas seguras han sido descubiertas.
     *
     * @return true si ganó, false si aún no gana.
     */
    public boolean verificarVictoria() {
        int casillasSeguras = FILAS * COLUMNAS - TOTAL_MINAS;
        int casillasSegurasDescubiertas = contarCasillasSegurasDescubiertas();

        return casillasSegurasDescubiertas == casillasSeguras;
    }

    /**
     * Cuenta cuántas casillas seguras han sido descubiertas.
     *
     * @return número de casillas seguras descubiertas.
     */
    public int contarCasillasSegurasDescubiertas() {
        int contador = 0;

        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                Casilla casilla = casillas[fila][columna];

                if (!casilla.contieneMina() && casilla.estaDescubierta()) {
                    contador++;
                }
            }
        }

        return contador;
    }

    /**
     * Cuenta cuántas casillas están marcadas.
     *
     * @return cantidad de casillas marcadas.
     */
    public int contarCasillasMarcadas() {
        int contador = 0;

        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                if (casillas[fila][columna].estaMarcada()) {
                    contador++;
                }
            }
        }

        return contador;
    }

    /**
     * Revela todas las casillas del tablero.
     * Se usa al finalizar la partida por victoria o derrota.
     */
    public void revelarTodasLasCasillas() {
        for (int fila = 0; fila < FILAS; fila++) {
            for (int columna = 0; columna < COLUMNAS; columna++) {
                casillas[fila][columna].revelarForzadamente();
            }
        }
    }

    /**
     * Obtiene una casilla usando una coordenada.
     *
     * @param coordenada coordenada de la casilla.
     * @return casilla encontrada.
     */
    public Casilla obtenerCasilla(Coordenada coordenada) {
        validarCoordenada(coordenada);
        return casillas[coordenada.getFila()][coordenada.getColumna()];
    }

    /**
     * Obtiene una casilla por fila y columna.
     *
     * @param fila fila de la casilla.
     * @param columna columna de la casilla.
     * @return casilla encontrada.
     */
    public Casilla obtenerCasilla(int fila, int columna) {
        if (!posicionValida(fila, columna)) {
            throw new ArrayIndexOutOfBoundsException("La posición está fuera del tablero.");
        }

        return casillas[fila][columna];
    }

    /**
     * Valida que la coordenada no sea nula.
     *
     * @param coordenada coordenada a validar.
     */
    private void validarCoordenada(Coordenada coordenada) {
        if (coordenada == null) {
            throw new IllegalArgumentException("La coordenada no puede ser nula.");
        }
    }

    /**
     * Verifica si una posición está dentro del tablero.
     *
     * @param fila fila a validar.
     * @param columna columna a validar.
     * @return true si está dentro del tablero, false si no.
     */
    private boolean posicionValida(int fila, int columna) {
        return fila >= 0 && fila < FILAS && columna >= 0 && columna < COLUMNAS;
    }

    /**
     * Devuelve la matriz completa de casillas.
     *
     * @return matriz del tablero.
     */
    public Casilla[][] getCasillas() {
        return casillas;
    }

    public int getFilas() {
        return FILAS;
    }

    public int getColumnas() {
        return COLUMNAS;
    }

    public int getTotalMinas() {
        return TOTAL_MINAS;
    }

    public int getTotalCasillasSeguras() {
        return FILAS * COLUMNAS - TOTAL_MINAS;
    }

    public int getCasillasRestantesParaGanar() {
        return getTotalCasillasSeguras() - contarCasillasSegurasDescubiertas();
    }
}