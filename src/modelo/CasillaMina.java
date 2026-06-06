package modelo;

/**
 * Clase que representa una casilla que contiene una mina dentro del tablero.
 *
 * Hereda de la clase Casilla, por lo tanto aplica herencia.
 * También aplica polimorfismo porque sobrescribe los métodos
 * contieneMina() y obtenerSimboloReal().
 */
public class CasillaMina extends Casilla {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor de la casilla con mina.
     *
     * @param fila número de fila donde se encuentra la mina.
     * @param columna número de columna donde se encuentra la mina.
     */
    public CasillaMina(int fila, int columna) {
        super(fila, columna);
    }

    /**
     * Indica que esta casilla sí contiene una mina.
     *
     * @return true porque esta clase representa una mina.
     */
    @Override
    public boolean contieneMina() {
        return true;
    }

    /**
     * Devuelve el símbolo real de la casilla cuando se revela.
     * Según el enunciado, X representa la ubicación de una mina.
     *
     * @return símbolo X.
     */
    @Override
    public char obtenerSimboloReal() {
        return 'X';
    }
}