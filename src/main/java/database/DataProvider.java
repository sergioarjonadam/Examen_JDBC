package database;

import com.mysql.cj.jdbc.MysqlDataSource;

import javax.sql.DataSource;
import java.util.logging.Logger;

/**
 * Clase que proporciona una fuente de datos (DataSource) para la conexión a la base de datos.
 * Utiliza un patrón Singleton para garantizar que solo exista una instancia de DataSource.
 */
public class DataProvider {
    private static Logger logger = Logger.getLogger(DataProvider.class.getName());
    private static DataSource dataSource;

    /**
     * Constructor privado para evitar la instanciación de la clase.
     */
    private DataProvider() {}

    /**
     * Obtiene una instancia de DataSource configurada con los parámetros proporcionados.
     * Si la instancia ya existe, se devuelve la existente.
     *
     * @param url La URL de la base de datos.
     * @param user El nombre de usuario para la conexión.
     * @param password La contraseña para la conexión.
     * @return Una instancia de DataSource configurada.
     */
    public static DataSource getDataSource(String url, String user, String password) {
        if(dataSource == null) {
            var ds = new MysqlDataSource();
            ds.setURL(url);
            ds.setUser(user);
            ds.setPassword(password);
            dataSource = ds;
        }
        return dataSource;
    }

    /**
     * Obtiene la instancia existente de DataSource.
     * Si no se ha configurado previamente, devolverá null.
     *
     * @return La instancia existente de DataSource o null si no está configurada.
     */
    public static DataSource getDataSource() {
        return dataSource;
    }
}

