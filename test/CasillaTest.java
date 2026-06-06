import excepciones.CasillaMarcadaException;
import excepciones.CasillaYaDescubiertaException;
import modelo.CasillaMina;
import modelo.CasillaSegura;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para validar el comportamiento de las casillas
 * del juego Buscaminas.
 *
 * Estas pruebas ayudan a cumplir el requisito de pruebas unitarias
 * y TDD solicitado en el examen práctico.
 */
public class CasillaTest {

    @Test
    public void casillaSeguraNuevaNoDebeEstarDescubierta() {
        CasillaSegura casilla = new CasillaSegura(0, 0);

        assertFalse(casilla.estaDescubierta());
    }

    @Test
    public void casillaSeguraNuevaNoDebeEstarMarcada() {
        CasillaSegura casilla = new CasillaSegura(0, 0);

        assertFalse(casilla.estaMarcada());
    }

    @Test
    public void casillaSeguraNoDebeContenerMina() {
        CasillaSegura casilla = new CasillaSegura(0, 0);

        assertFalse(casilla.contieneMina());
    }

    @Test
    public void casillaMinaDebeContenerMina() {
        CasillaMina casilla = new CasillaMina(0, 0);

        assertTrue(casilla.contieneMina());
    }

    @Test
    public void casillaMinaDebeMostrarSimboloXCuandoSeRevela() {
        CasillaMina casilla = new CasillaMina(0, 0);

        assertEquals('X', casilla.obtenerSimboloReal());
    }

    @Test
    public void casillaSeguraSinMinasAlrededorDebeMostrarV() {
        CasillaSegura casilla = new CasillaSegura(0, 0);
        casilla.setMinasAlrededor(0);

        assertEquals('V', casilla.obtenerSimboloReal());
    }

    @Test
    public void casillaSeguraConMinasAlrededorDebeMostrarNumero() {
        CasillaSegura casilla = new CasillaSegura(0, 0);
        casilla.setMinasAlrededor(3);

        assertEquals('3', casilla.obtenerSimboloReal());
    }

    @Test
    public void casillaCubiertaDebeMostrarNumeral() {
        CasillaSegura casilla = new CasillaSegura(0, 0);

        assertEquals('#', casilla.obtenerSimboloVisible());
    }

    @Test
    public void casillaMarcadaDebeMostrarM() throws CasillaYaDescubiertaException {
        CasillaSegura casilla = new CasillaSegura(0, 0);

        casilla.marcar();

        assertTrue(casilla.estaMarcada());
        assertEquals('M', casilla.obtenerSimboloVisible());
    }

    @Test
    public void casillaPuedeSerDesmarcada() throws CasillaYaDescubiertaException {
        CasillaSegura casilla = new CasillaSegura(0, 0);

        casilla.marcar();
        casilla.desmarcar();

        assertFalse(casilla.estaMarcada());
        assertEquals('#', casilla.obtenerSimboloVisible());
    }

    @Test
    public void alternarMarcaDebeMarcarYDesmarcar() throws CasillaYaDescubiertaException {
        CasillaSegura casilla = new CasillaSegura(0, 0);

        casilla.alternarMarca();
        assertTrue(casilla.estaMarcada());

        casilla.alternarMarca();
        assertFalse(casilla.estaMarcada());
    }

    @Test
    public void revelarCasillaSeguraDebeCambiarEstadoADescubierta()
            throws CasillaYaDescubiertaException, CasillaMarcadaException {

        CasillaSegura casilla = new CasillaSegura(0, 0);

        boolean encontroMina = casilla.revelar();

        assertFalse(encontroMina);
        assertTrue(casilla.estaDescubierta());
    }

    @Test
    public void revelarCasillaMinaDebeRetornarTrue()
            throws CasillaYaDescubiertaException, CasillaMarcadaException {

        CasillaMina casilla = new CasillaMina(0, 0);

        boolean encontroMina = casilla.revelar();

        assertTrue(encontroMina);
        assertTrue(casilla.estaDescubierta());
    }

    @Test
    public void noSePuedeRevelarCasillaYaDescubierta()
            throws CasillaYaDescubiertaException, CasillaMarcadaException {

        CasillaSegura casilla = new CasillaSegura(0, 0);

        casilla.revelar();

        assertThrows(CasillaYaDescubiertaException.class, casilla::revelar);
    }

    @Test
    public void noSePuedeRevelarCasillaMarcada() throws CasillaYaDescubiertaException {
        CasillaSegura casilla = new CasillaSegura(0, 0);

        casilla.marcar();

        assertThrows(CasillaMarcadaException.class, casilla::revelar);
    }

    @Test
    public void noSePuedeMarcarCasillaDescubierta()
            throws CasillaYaDescubiertaException, CasillaMarcadaException {

        CasillaSegura casilla = new CasillaSegura(0, 0);

        casilla.revelar();

        assertThrows(CasillaYaDescubiertaException.class, casilla::marcar);
    }

    @Test
    public void coordenadaTextoDebeConvertirseCorrectamente() {
        CasillaSegura casilla = new CasillaSegura(0, 4);

        assertEquals("A5", casilla.obtenerCoordenadaTexto());
    }
}