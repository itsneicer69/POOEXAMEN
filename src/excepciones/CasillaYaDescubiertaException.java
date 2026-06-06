package excepciones;

/**
 * Excepción personalizada que se lanza cuando el jugador intenta
 * descubrir una casilla que ya fue revelada anteriormente.
 *
 * Esta excepción ayuda a controlar una regla específica del juego
 * Buscaminas y evita que se repita una acción innecesaria sobre
 * una casilla ya descubierta.
 */
public class CasillaYaDescubiertaException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor vacío con mensaje por defecto.
     */
    public CasillaYaDescubiertaException() {
        super("La casilla ya fue descubierta.");
    }

    /**
     * Constructor con mensaje personalizado.
     *
     * @param mensaje mensaje que describe el error ocurrido.
     */
    public CasillaYaDescubiertaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor con mensaje personalizado y causa.
     *
     * @param mensaje mensaje que describe el error ocurrido.
     * @param causa causa original de la excepción.
     */
    public CasillaYaDescubiertaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    /**
     * Constructor con causa del error.
     *
     * @param causa causa original de la excepción.
     */
    public CasillaYaDescubiertaException(Throwable causa) {
        super(causa);
    }
}