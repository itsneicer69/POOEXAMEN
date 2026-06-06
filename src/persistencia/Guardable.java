package persistencia;

import java.io.IOException;

/**
 * Interfaz que define el comportamiento básico para guardar y cargar objetos.
 *
 * Esta interfaz permite aplicar abstracción y cumple con el requisito
 * de usar interfaces dentro del proyecto.
 */
public interface Guardable {

    /**
     * Guarda un objeto serializable en una ruta específica.
     *
     * @param objeto objeto que se desea guardar.
     * @param ruta ruta del archivo donde se guardará la información.
     * @throws IOException si ocurre un error al guardar el archivo.
     */
    void guardar(Object objeto, String ruta) throws IOException;

    /**
     * Carga un objeto desde una ruta específica.
     *
     * @param ruta ruta del archivo que se desea cargar.
     * @return objeto cargado desde el archivo.
     * @throws IOException si ocurre un error al leer el archivo.
     * @throws ClassNotFoundException si la clase del objeto guardado no existe.
     */
    Object cargar(String ruta) throws IOException, ClassNotFoundException;
}