package excepciones;

/**
 * Excepción personalizada que se lanza cuando el jugador intenta
 * revelar una casilla que previamente fue marcada como posible mina.
 *
 * Esta excepción permite controlar una situación específica del juego
 * y evita que el jugador descubra accidentalmente una casilla marcada.
 */
public class CasillaMarcadaException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor vacío.
     */
    public CasillaMarcadaException() {
        super("La casilla está marcada y no puede ser revelada.");
    }

    /**
     * Constructor con mensaje personalizado.
     *
     * @param mensaje mensaje que describe el error ocurrido.
     */
    public CasillaMarcadaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor con mensaje y causa del error.
     *
     * @param mensaje mensaje que describe el error ocurrido.
     * @param causa causa original de la excepción.
     */
    public CasillaMarcadaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    /**
     * Constructor con causa del error.
     *
     * @param causa causa original de la excepción.
     */
    public CasillaMarcadaException(Throwable causa) {
        super(causa);
    }
}