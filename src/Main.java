import controlador.JuegoController;

/**
 * Clase principal del proyecto Buscaminas POO.
 *
 * Esta clase contiene el método main, que es el punto de entrada
 * de la aplicación. Su única responsabilidad es crear el controlador
 * del juego e iniciar la ejecución.
 *
 * Se mantiene simple para respetar el patrón MVC:
 * - Main solo inicia el programa.
 * - JuegoController controla el flujo del juego.
 * - VistaConsola muestra información al usuario.
 * - Las clases del paquete modelo manejan la lógica del Buscaminas.
 */
public class Main {

    public static void main(String[] args) {
        JuegoController juegoController = new JuegoController();
        juegoController.iniciar();
    }
}