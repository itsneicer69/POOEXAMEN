package modelo;

import java.io.Serializable;

/**
 * Clase que representa al jugador dentro del juego Buscaminas.
 *
 * Esta clase aplica encapsulamiento porque sus atributos son privados
 * y se accede a ellos mediante métodos públicos.
 */
public class Jugador implements Serializable {

    private static final long serialVersionUID = 1L;

    private String nombre;
    private int movimientos;
    private int partidasGanadas;
    private int partidasPerdidas;

    /**
     * Constructor principal del jugador.
     *
     * @param nombre nombre ingresado por el usuario.
     */
    public Jugador(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Jugador";
        } else {
            this.nombre = nombre.trim();
        }

        this.movimientos = 0;
        this.partidasGanadas = 0;
        this.partidasPerdidas = 0;
    }

    /**
     * Aumenta en uno la cantidad de movimientos realizados.
     */
    public void aumentarMovimientos() {
        movimientos++;
    }

    /**
     * Reinicia los movimientos del jugador.
     * Se puede usar al comenzar una nueva partida.
     */
    public void reiniciarMovimientos() {
        movimientos = 0;
    }

    /**
     * Registra una partida ganada.
     */
    public void registrarVictoria() {
        partidasGanadas++;
    }

    /**
     * Registra una partida perdida.
     */
    public void registrarDerrota() {
        partidasPerdidas++;
    }

    /**
     * Obtiene el nombre del jugador.
     *
     * @return nombre del jugador.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre del jugador.
     *
     * @param nombre nuevo nombre del jugador.
     */
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre.trim();
        }
    }

    /**
     * Obtiene la cantidad de movimientos realizados.
     *
     * @return número de movimientos.
     */
    public int getMovimientos() {
        return movimientos;
    }

    /**
     * Asigna manualmente la cantidad de movimientos.
     *
     * @param movimientos cantidad de movimientos.
     */
    public void setMovimientos(int movimientos) {
        if (movimientos >= 0) {
            this.movimientos = movimientos;
        }
    }

    /**
     * Obtiene la cantidad de partidas ganadas.
     *
     * @return partidas ganadas.
     */
    public int getPartidasGanadas() {
        return partidasGanadas;
    }

    /**
     * Asigna la cantidad de partidas ganadas.
     *
     * @param partidasGanadas partidas ganadas.
     */
    public void setPartidasGanadas(int partidasGanadas) {
        if (partidasGanadas >= 0) {
            this.partidasGanadas = partidasGanadas;
        }
    }

    /**
     * Obtiene la cantidad de partidas perdidas.
     *
     * @return partidas perdidas.
     */
    public int getPartidasPerdidas() {
        return partidasPerdidas;
    }

    /**
     * Asigna la cantidad de partidas perdidas.
     *
     * @param partidasPerdidas partidas perdidas.
     */
    public void setPartidasPerdidas(int partidasPerdidas) {
        if (partidasPerdidas >= 0) {
            this.partidasPerdidas = partidasPerdidas;
        }
    }

    /**
     * Obtiene el total de partidas jugadas.
     *
     * @return total de partidas.
     */
    public int getTotalPartidas() {
        return partidasGanadas + partidasPerdidas;
    }

    /**
     * Devuelve la información resumida del jugador.
     *
     * @return texto con datos del jugador.
     */
    public String obtenerResumen() {
        return "Jugador: " + nombre
                + " | Movimientos: " + movimientos
                + " | Ganadas: " + partidasGanadas
                + " | Perdidas: " + partidasPerdidas;
    }

    @Override
    public String toString() {
        return obtenerResumen();
    }
}