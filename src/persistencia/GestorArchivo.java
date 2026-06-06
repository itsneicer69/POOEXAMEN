package persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Clase encargada de guardar y cargar partidas del juego Buscaminas.
 *
 * Utiliza serialización binaria para almacenar objetos completos en un archivo.
 * Esto permite guardar el estado del tablero, jugador y estado del juego.
 */
public class GestorArchivo implements Guardable {

    /**
     * Guarda un objeto serializable en la ruta indicada.
     *
     * @param objeto objeto que se desea guardar.
     * @param ruta ruta del archivo de guardado.
     * @throws IOException si ocurre un error al guardar.
     */
    @Override
    public void guardar(Object objeto, String ruta) throws IOException {
        if (objeto == null) {
            throw new IllegalArgumentException("No se puede guardar un objeto nulo.");
        }

        if (ruta == null || ruta.trim().isEmpty()) {
            throw new IllegalArgumentException("La ruta del archivo no puede estar vacía.");
        }

        File archivo = new File(ruta);
        File carpetaPadre = archivo.getParentFile();

        if (carpetaPadre != null && !carpetaPadre.exists()) {
            boolean carpetaCreada = carpetaPadre.mkdirs();

            if (!carpetaCreada) {
                throw new IOException("No se pudo crear la carpeta de guardado.");
            }
        }

        try (ObjectOutputStream salida = new ObjectOutputStream(new FileOutputStream(archivo))) {
            salida.writeObject(objeto);
        }
    }

    /**
     * Carga un objeto serializado desde la ruta indicada.
     *
     * @param ruta ruta del archivo guardado.
     * @return objeto leído desde el archivo.
     * @throws IOException si ocurre un error al leer.
     * @throws ClassNotFoundException si la clase guardada no coincide con el proyecto.
     */
    @Override
    public Object cargar(String ruta) throws IOException, ClassNotFoundException {
        if (ruta == null || ruta.trim().isEmpty()) {
            throw new IllegalArgumentException("La ruta del archivo no puede estar vacía.");
        }

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            throw new IOException("El archivo de guardado no existe.");
        }

        if (!archivo.isFile()) {
            throw new IOException("La ruta indicada no corresponde a un archivo válido.");
        }

        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(archivo))) {
            return entrada.readObject();
        }
    }

    /**
     * Verifica si existe un archivo guardado.
     *
     * @param ruta ruta del archivo.
     * @return true si el archivo existe, false en caso contrario.
     */
    public boolean existeArchivo(String ruta) {
        if (ruta == null || ruta.trim().isEmpty()) {
            return false;
        }

        File archivo = new File(ruta);
        return archivo.exists() && archivo.isFile();
    }

    /**
     * Elimina un archivo guardado.
     *
     * @param ruta ruta del archivo.
     * @return true si se eliminó correctamente, false si no se pudo eliminar.
     */
    public boolean eliminarArchivo(String ruta) {
        if (ruta == null || ruta.trim().isEmpty()) {
            return false;
        }

        File archivo = new File(ruta);

        if (!archivo.exists()) {
            return false;
        }

        return archivo.delete();
    }
}