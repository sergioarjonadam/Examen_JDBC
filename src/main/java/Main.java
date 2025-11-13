import dao.PeliculaDAO;
import database.DataProvider;
import models.Pelicula;

import javax.sql.DataSource;

public class Main {
    public static void main(String[] args) {

        DataSource dataSource = DataProvider.getDataSource(
                "jdbc:mysql://localhost:3306/peliculas_examen",
                System.getenv("MYSQL_USER"),
                System.getenv("MYSQL_PASSWORD")
        );
        PeliculaDAO peliculaDAO = new PeliculaDAO(dataSource);

        //Añadir una nueva pelicula
        peliculaDAO.save(new Pelicula(0,"Inception2", "NUEVO", 2010)).ifPresentOrElse(
                peli -> System.out.println("Pelicula guardada: " + peli),
                () -> System.out.println("Error al guardar la pelicula")
        );

        //Contar el total de peliculas
        int totalPeliculas = peliculaDAO.getAll().size();
        System.out.println("Total de peliculas en la base de datos: " + totalPeliculas);

        //Renombrar el género de todas las peliculas de un género específico
        String generoAntiguo = "Sci-Fi";
        String generoNuevo = "Ciencia Ficción";
        peliculaDAO.renameGenero(generoAntiguo, generoNuevo).orElse(0);

        //Ver todas las peliculas
        peliculaDAO.getAll().forEach(System.out::println);

    }

}
