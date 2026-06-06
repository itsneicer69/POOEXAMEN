package excepciones;

/**
 * Excepción personalizada que se lanza cuando el jugador ingresa
 * una coordenada incorrecta, incompleta o fuera del formato permitido.
 *
 * Ejemplos de coordenadas inválidas:
 * - A0
 * - Z20
 * - AA5
 * - 15
 * - Texto vacío
 */
public class CoordenadaInvalidaException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor vacío con mensaje por defecto.
     */
    public CoordenadaInvalidaException() {
        super("La coordenada ingresada no es válida.");
    }

    /**
     * Constructor con mensaje personalizado.
     *
     * @param mensaje mensaje que describe el error ocurrido.
     */
    public CoordenadaInvalidaException(String mensaje) {
        super(mensaje);
    }

    /**
     * Constructor con mensaje personalizado y causa.
     *
     * @param mensaje mensaje que describe el error ocurrido.
     * @param causa causa original de la excepción.
     */
    public CoordenadaInvalidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }

    /**
     * Constructor con causa del error.
     *
     * @param causa causa original de la excepción.
     */
    public CoordenadaInvalidaException(Throwable causa) {
        super(causa);
    }
}