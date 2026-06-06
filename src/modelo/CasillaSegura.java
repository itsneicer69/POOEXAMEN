package modelo;

/**
 * Clase que representa una casilla segura dentro del tablero de Buscaminas.
 *
 * Esta clase hereda de Casilla, por lo tanto aplica herencia.
 * También aplica polimorfismo porque sobrescribe los métodos
 * contieneMina() y obtenerSimboloReal().
 */
public class CasillaSegura extends Casilla {

    private static final long serialVersionUID = 1L;

    private int minasAlrededor;

    /**
     * Constructor de la clase CasillaSegura.
     *
     * @param fila número de fila de la casilla.
     * @param columna número de columna de la casilla.
     */
    public CasillaSegura(int fila, int columna) {
        super(fila, columna);
        this.minasAlrededor = 0;
    }

    /**
     * Indica que esta casilla no contiene mina.
     *
     * @return false porque es una casilla segura.
     */
    @Override
    public boolean contieneMina() {
        return false;
    }

    /**
     * Devuelve el símbolo real de la casilla cuando ya fue descubierta.
     *
     * Si no tiene minas alrededor, muestra V.
     * Si tiene minas alrededor, muestra un número del 1 al 8.
     *
     * @return símbolo real de la casilla segura.
     */
    @Override
    public char obtenerSimboloReal() {
        if (minasAlrededor == 0) {
            return 'V';
        }

        return Character.forDigit(minasAlrededor, 10);
    }

    /**
     * Aumenta en uno la cantidad de minas alrededor.
     */
    public void incrementarMinasAlrededor() {
        this.minasAlrededor++;
    }

    /**
     * Reinicia la cantidad de minas alrededor a cero.
     */
    public void reiniciarMinasAlrededor() {
        this.minasAlrededor = 0;
    }

    /**
     * Asigna la cantidad de minas alrededor de la casilla.
     *
     * @param minasAlrededor número de minas cercanas.
     */
    public void setMinasAlrededor(int minasAlrededor) {
        if (minasAlrededor < 0 || minasAlrededor > 8) {
            throw new IllegalArgumentException("La cantidad de minas alrededor debe estar entre 0 y 8.");
        }

        this.minasAlrededor = minasAlrededor;
    }

    /**
     * Obtiene la cantidad de minas alrededor de la casilla.
     *
     * @return número de minas cercanas.
     */
    public int getMinasAlrededor() {
        return minasAlrededor;
    }

    /**
     * Verifica si la casilla está vacía, es decir,
     * si no tiene minas alrededor.
     *
     * @return true si no tiene minas alrededor, false en caso contrario.
     */
    public boolean estaVacia() {
        return minasAlrededor == 0;
    }
}