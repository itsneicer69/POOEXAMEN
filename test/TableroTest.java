import excepciones.CasillaMarcadaException;
import excepciones.CasillaYaDescubiertaException;
import modelo.Casilla;
import modelo.Coordenada;
import modelo.Tablero;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para validar el comportamiento del tablero
 * del juego Buscaminas.
 *
 * Estas pruebas verifican:
 * - Creación correcta del tablero.
 * - Cantidad de filas y columnas.
 * - Cantidad exacta de minas.
 * - Marcado de casillas.
 * - Revelado de casillas.
 * - Condición de victoria.
 * - Manejo de errores con coordenadas inválidas o nulas.
 */
public class TableroTest {

    private Tablero tablero;

    @BeforeEach
    public void prepararPrueba() {
        tablero = new Tablero();
    }

    @Test
    public void tableroDebeTenerDiezFilas() {
        assertEquals(10, tablero.getFilas());
    }

    @Test
    public void tableroDebeTenerDiezColumnas() {
        assertEquals(10, tablero.getColumnas());
    }

    @Test
    public void tableroDebeTenerCienCasillas() {
        Casilla[][] casillas = tablero.getCasillas();

        int totalCasillas = casillas.length * casillas[0].length;

        assertEquals(100, totalCasillas);
    }

    @Test
    public void tableroDebeTenerDiezMinas() {
        int contadorMinas = contarMinas();

        assertEquals(10, contadorMinas);
    }

    @Test
    public void tableroDebeTenerNoventaCasillasSeguras() {
        int casillasSeguras = 100 - contarMinas();

        assertEquals(90, casillasSeguras);
        assertEquals(90, tablero.getTotalCasillasSeguras());
    }

    @Test
    public void tableroNuevoNoDebeTenerCasillasMarcadas() {
        assertEquals(0, tablero.contarCasillasMarcadas());
    }

    @Test
    public void tableroNuevoNoDebeTenerCasillasSegurasDescubiertas() {
        assertEquals(0, tablero.contarCasillasSegurasDescubiertas());
    }

    @Test
    public void tableroNuevoNoDebeEstarGanado() {
        assertFalse(tablero.verificarVictoria());
    }

    @Test
    public void obtenerCasillaValidaNoDebeSerNull() {
        Casilla casilla = tablero.obtenerCasilla(0, 0);

        assertNotNull(casilla);
    }

    @Test
    public void obtenerCasillaFueraDelTableroDebeLanzarExcepcion() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> tablero.obtenerCasilla(10, 0));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> tablero.obtenerCasilla(0, 10));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> tablero.obtenerCasilla(-1, 0));
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> tablero.obtenerCasilla(0, -1));
    }

    @Test
    public void marcarCasillaDebeAumentarCantidadDeMarcadas()
            throws Exception {

        Coordenada coordenada = buscarCoordenadaSeguraNoDescubierta();

        tablero.marcarCasilla(coordenada);

        assertEquals(1, tablero.contarCasillasMarcadas());
        assertTrue(tablero.obtenerCasilla(coordenada).estaMarcada());
    }

    @Test
    public void marcarDosVecesDebeMarcarYDesmarcar()
            throws Exception {

        Coordenada coordenada = buscarCoordenadaSeguraNoDescubierta();

        tablero.marcarCasilla(coordenada);
        assertTrue(tablero.obtenerCasilla(coordenada).estaMarcada());
        assertEquals(1, tablero.contarCasillasMarcadas());

        tablero.marcarCasilla(coordenada);
        assertFalse(tablero.obtenerCasilla(coordenada).estaMarcada());
        assertEquals(0, tablero.contarCasillasMarcadas());
    }

    @Test
    public void revelarCasillaSeguraNoDebeEncontrarMina()
            throws Exception {

        Coordenada coordenadaSegura = buscarCoordenadaSeguraNoDescubierta();

        boolean encontroMina = tablero.revelarCasilla(coordenadaSegura);

        assertFalse(encontroMina);
        assertTrue(tablero.obtenerCasilla(coordenadaSegura).estaDescubierta());
    }

    @Test
    public void revelarCasillaMinaDebeRetornarTrue()
            throws Exception {

        Coordenada coordenadaMina = buscarCoordenadaConMina();

        boolean encontroMina = tablero.revelarCasilla(coordenadaMina);

        assertTrue(encontroMina);
        assertTrue(tablero.obtenerCasilla(coordenadaMina).estaDescubierta());
    }

    @Test
    public void noSePuedeRevelarUnaCasillaYaDescubierta()
            throws Exception {

        Coordenada coordenada = buscarCoordenadaSeguraNoDescubierta();

        tablero.revelarCasilla(coordenada);

        assertThrows(CasillaYaDescubiertaException.class, () -> tablero.revelarCasilla(coordenada));
    }

    @Test
    public void noSePuedeRevelarUnaCasillaMarcada()
            throws Exception {

        Coordenada coordenada = buscarCoordenadaSeguraNoDescubierta();

        tablero.marcarCasilla(coordenada);

        assertThrows(CasillaMarcadaException.class, () -> tablero.revelarCasilla(coordenada));
    }

    @Test
    public void noSePuedeMarcarUnaCasillaYaDescubierta()
            throws Exception {

        Coordenada coordenada = buscarCoordenadaSeguraNoDescubierta();

        tablero.revelarCasilla(coordenada);

        assertThrows(CasillaYaDescubiertaException.class, () -> tablero.marcarCasilla(coordenada));
    }

    @Test
    public void revelarTodasLasCasillasDebeDescubrirTodoElTablero() {
        tablero.revelarTodasLasCasillas();

        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                assertTrue(tablero.obtenerCasilla(fila, columna).estaDescubierta());
            }
        }
    }

    @Test
    public void verificarVictoriaDebeSerTrueCuandoTodasLasSegurasEstanDescubiertas() {
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Casilla casilla = tablero.obtenerCasilla(fila, columna);

                if (!casilla.contieneMina()) {
                    casilla.revelarForzadamente();
                }
            }
        }

        assertTrue(tablero.verificarVictoria());
    }

    @Test
    public void casillasRestantesParaGanarDebeIniciarEnNoventa() {
        assertEquals(90, tablero.getCasillasRestantesParaGanar());
    }

    @Test
    public void revelarUnaCasillaSeguraDebeReducirCasillasRestantes()
            throws Exception {

        int restantesAntes = tablero.getCasillasRestantesParaGanar();

        Coordenada coordenada = buscarCoordenadaSeguraNoDescubierta();
        tablero.revelarCasilla(coordenada);

        int restantesDespues = tablero.getCasillasRestantesParaGanar();

        assertTrue(restantesDespues < restantesAntes);
    }

    @Test
    public void obtenerCasillaConCoordenadaNulaDebeLanzarExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> tablero.obtenerCasilla(null));
    }

    @Test
    public void revelarCasillaConCoordenadaNulaDebeLanzarExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> tablero.revelarCasilla(null));
    }

    @Test
    public void marcarCasillaConCoordenadaNulaDebeLanzarExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> tablero.marcarCasilla(null));
    }

    /**
     * Cuenta cuántas minas tiene el tablero.
     *
     * @return cantidad de minas encontradas.
     */
    private int contarMinas() {
        int contador = 0;

        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                if (tablero.obtenerCasilla(fila, columna).contieneMina()) {
                    contador++;
                }
            }
        }

        return contador;
    }

    /**
     * Busca una coordenada segura para usarla en las pruebas.
     *
     * @return coordenada de una casilla sin mina.
     * @throws Exception si no se encuentra una casilla segura.
     */
    private Coordenada buscarCoordenadaSeguraNoDescubierta() throws Exception {
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Casilla casilla = tablero.obtenerCasilla(fila, columna);

                if (!casilla.contieneMina() && !casilla.estaDescubierta()) {
                    return new Coordenada(fila, columna);
                }
            }
        }

        throw new Exception("No se encontró una casilla segura disponible para la prueba.");
    }

    /**
     * Busca una coordenada que contenga mina para probar la derrota.
     *
     * @return coordenada de una casilla con mina.
     * @throws Exception si no se encuentra una mina.
     */
    private Coordenada buscarCoordenadaConMina() throws Exception {
        for (int fila = 0; fila < tablero.getFilas(); fila++) {
            for (int columna = 0; columna < tablero.getColumnas(); columna++) {
                Casilla casilla = tablero.obtenerCasilla(fila, columna);

                if (casilla.contieneMina()) {
                    return new Coordenada(fila, columna);
                }
            }
        }

        throw new Exception("No se encontró una mina en el tablero.");
    }
}