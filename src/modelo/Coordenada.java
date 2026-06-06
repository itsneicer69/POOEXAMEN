package modelo;

import excepciones.CoordenadaInvalidaException;

import java.io.Serializable;

/**
 * Clase que representa una coordenada del tablero de Buscaminas.
 *
 * Convierte entradas como A1, A5, B10 o J3 en posiciones de matriz.
 * Ejemplo:
 * A1  -> fila 0, columna 0
 * A5  -> fila 0, columna 4
 * J10 -> fila 9, columna 9
 */
public class Coordenada implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int fila;
    private final int columna;

    /**
     * Constructor de la coordenada.
     *
     * @param fila fila de la matriz.
     * @param columna columna de la matriz.
     * @throws CoordenadaInvalidaException si la posición está fuera del tablero.
     */
    public Coordenada(int fila, int columna) throws CoordenadaInvalidaException {
        if (fila < 0 || fila >= Tablero.FILAS || columna < 0 || columna >= Tablero.COLUMNAS) {
            throw new CoordenadaInvalidaException("La coordenada está fuera del tablero 10x10.");
        }

        this.fila = fila;
        this.columna = columna;
    }

    /**
     * Convierte una coordenada escrita por el usuario en una coordenada válida.
     *
     * @param texto coordenada escrita, por ejemplo A5.
     * @return objeto Coordenada.
     * @throws CoordenadaInvalidaException si el formato es incorrecto.
     */
    public static Coordenada desdeTexto(String texto) throws CoordenadaInvalidaException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new CoordenadaInvalidaException("Debe ingresar una coordenada. Ejemplo: A5");
        }

        texto = texto.trim().toUpperCase();

        if (texto.length() < 2 || texto.length() > 3) {
            throw new CoordenadaInvalidaException(
                    "Formato inválido. Use una letra de A a J y un número de 1 a 10. Ejemplo: A5"
            );
        }

        char letraFila = texto.charAt(0);

        if (letraFila < 'A' || letraFila > 'J') {
            throw new CoordenadaInvalidaException("La fila debe estar entre A y J.");
        }

        String numeroTexto = texto.substring(1);
        int numeroColumna;

        try {
            numeroColumna = Integer.parseInt(numeroTexto);
        } catch (NumberFormatException e) {
            throw new CoordenadaInvalidaException("La columna debe ser un número entre 1 y 10.");
        }

        if (numeroColumna < 1 || numeroColumna > 10) {
            throw new CoordenadaInvalidaException("La columna debe estar entre 1 y 10.");
        }

        int fila = letraFila - 'A';
        int columna = numeroColumna - 1;

        return new Coordenada(fila, columna);
    }

    /**
     * Obtiene la fila de la coordenada.
     *
     * @return fila de la matriz.
     */
    public int getFila() {
        return fila;
    }

    /**
     * Obtiene la columna de la coordenada.
     *
     * @return columna de la matriz.
     */
    public int getColumna() {
        return columna;
    }

    /**
     * Convierte la coordenada nuevamente a texto.
     *
     * @return coordenada en formato A1, B5, J10, etc.
     */
    public String obtenerTexto() {
        char letraFila = (char) ('A' + fila);
        int numeroColumna = columna + 1;

        return letraFila + String.valueOf(numeroColumna);
    }

    @Override
    public String toString() {
        return obtenerTexto();
    }
}