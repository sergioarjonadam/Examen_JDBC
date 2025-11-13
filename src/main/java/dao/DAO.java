package dao;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz genérica DAO (Data Access Object) para definir operaciones CRUD básicas.
 *
 * @param <T> El tipo de entidad que será gestionada por la implementación del DAO.
 */
public interface DAO<T> {

    /**
     * Guarda una entidad en la base de datos.
     *
     * @param t La entidad a guardar.
     * @return Un Optional que contiene la entidad guardada si la operación fue exitosa.
     */
    Optional<T> save(T t);

    /**
     * Obtiene todas las entidades de la base de datos.
     *
     * @return Una lista de todas las entidades obtenidas.
     */
    List<T> getAll();

    /**
     * Renombra un género en todas las entidades que lo contienen.
     *
     * @param generoAntiguo El nombre del género a renombrar.
     * @param generoNuevo El nuevo nombre del género.
     * @return Un Optional que contiene el número de filas afectadas si la operación fue exitosa.
     */
    Optional<Integer> renameGenero(String generoAntiguo, String generoNuevo);
}

