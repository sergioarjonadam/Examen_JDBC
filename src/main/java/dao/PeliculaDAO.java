package dao;

import models.Pelicula;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * Clase DAO para gestionar operaciones CRUD relacionadas con la entidad Pelicula.
 */
public class PeliculaDAO implements DAO<Pelicula> {
    private Logger logger = Logger.getLogger(Pelicula.class.getName());
    private DataSource ds;

    /**
     * Constructor que inicializa el DAO con un DataSource.
     *
     * @param ds DataSource para gestionar las conexiones a la base de datos.
     */
    public PeliculaDAO(DataSource ds) {
        this.ds = ds;
        logger.info("PeliculaDAO inicializado");
    }

    /**
     * Mapea un ResultSet a un objeto Pelicula.
     *
     * @param rs ResultSet obtenido de una consulta SQL.
     * @return Objeto Pelicula mapeado.
     * @throws java.sql.SQLException Si ocurre un error al acceder al ResultSet.
     */
    private Pelicula mapper(java.sql.ResultSet rs) throws java.sql.SQLException {
        return new Pelicula(
                rs.getInt("id"),
                rs.getString("titulo"),
                rs.getString("genero"),
                rs.getInt("año")
        );
    }

    /**
     * Guarda una nueva pelicula en la base de datos.
     *
     * @param peli Objeto Pelicula a guardar.
     * @return Optional que contiene la pelicula guardada si la operación fue exitosa.
     */
    @Override
    public Optional<Pelicula> save(Pelicula peli) {
        final String sql = "INSERT INTO pelicula (titulo, genero, año) VALUES (?, ?, ?)";

        try (Connection conn = ds.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {
            pstmt.setString(1, peli.getTitulo());
            pstmt.setString(2, peli.getGenero());
            pstmt.setInt(3, peli.getAnio());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                logger.info("Pelicula guardado correctamente");
                return Optional.of(peli);
            } else {
                logger.warning("No se pudo guardar la pelicula");
            }
        } catch (Exception e) {
            logger.severe("Error al guardar la pelicula: " + e.getMessage());
        }

        return Optional.empty();
    }

    /**
     * Obtiene todas las peliculas de la base de datos.
     *
     * @return Lista de peliculas obtenidas.
     */
    @Override
    public List<Pelicula> getAll() {
        final String sql = "SELECT * FROM pelicula";

        try (Connection conn = ds.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             java.sql.ResultSet rs = pstmt.executeQuery())
        {
            List<Pelicula> peliculas = new ArrayList<>();
            while (rs.next()) {
                peliculas.add(mapper(rs));
            }
            logger.info("Peliculas obtenidas correctamente");
            return peliculas;
        } catch (Exception e) {
            logger.severe("Error al obtener las pelicuas: " + e.getMessage());
        }

        return new ArrayList<>();
    }

    /**
     * Renombra un género en todas las peliculas que lo contienen.
     *
     * @param generoAntiguo Nombre del género a renombrar.
     * @param generoNuevo Nuevo nombre del género.
     * @return Optional que contiene el número de filas afectadas si la operación fue exitosa.
     */
    @Override
    public Optional<Integer> renameGenero(String generoAntiguo, String generoNuevo) {
        final String sql = "UPDATE pelicula SET genero = ? WHERE genero = ?";

        try (Connection conn = ds.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql))
        {
            pstmt.setString(1, generoNuevo);
            pstmt.setString(2, generoAntiguo);

            int filasAfectadas = pstmt.executeUpdate();
            logger.info("Género renombrado correctamente, filas afectadas: " + filasAfectadas);
            return Optional.of(filasAfectadas);
        } catch (Exception e) {
            logger.severe("Error al renombrar el género: " + e.getMessage());
        }
        return Optional.empty();
    }
}



