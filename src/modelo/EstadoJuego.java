package modelo;

import java.io.Serializable;

/**
 * Enum que representa los estados posibles de una partida de Buscaminas.
 *
 * Esta clase ayuda a controlar el flujo del juego:
 * - EN_CURSO: la partida todavía continúa.
 * - VICTORIA: el jugador descubrió todas las casillas seguras.
 * - DERROTA: el jugador descubrió una mina.
 */
public enum EstadoJuego implements Serializable {

    EN_CURSO("La partida está en curso."),
    VICTORIA("El jugador ha ganado la partida."),
    DERROTA("El jugador ha perdido la partida.");

    private final String descripcion;

    /**
     * Constructor del enum EstadoJuego.
     *
     * @param descripcion texto descriptivo del estado.
     */
    EstadoJuego(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene la descripción del estado actual.
     *
     * @return descripción del estado.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Verifica si la partida sigue activa.
     *
     * @return true si el estado es EN_CURSO, false en caso contrario.
     */
    public boolean estaEnCurso() {
        return this == EN_CURSO;
    }

    /**
     * Verifica si la partida terminó.
     *
     * @return true si el jugador ganó o perdió.
     */
    public boolean estaFinalizado() {
        return this == VICTORIA || this == DERROTA;
    }

    /**
     * Verifica si el estado corresponde a victoria.
     *
     * @return true si el jugador ganó.
     */
    public boolean esVictoria() {
        return this == VICTORIA;
    }

    /**
     * Verifica si el estado corresponde a derrota.
     *
     * @return true si el jugador perdió.
     */
    public boolean esDerrota() {
        return this == DERROTA;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}