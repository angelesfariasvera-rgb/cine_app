package app;

import model.Pelicula;
import model.Funcion;
import service.CineService;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {

        // Creamos las películas disponibles con su nombre y duración
        Pelicula peli1 = new Pelicula("Spiderman", LocalTime.of(2,10));
        Pelicula peli2 = new Pelicula("Batman", LocalTime.of(2,55));

        // Creamos las funciones (proyecciones) asociando cada película a un horario
        Funcion funcion1 = new Funcion(peli1, LocalTime.of(19,30));
        Funcion funcion2 = new Funcion(peli2, LocalTime.of(22,30));

        // Creamos el servicio principal del cine
        CineService cine = new CineService();

        // Cargamos las funciones en la cartelera
        cine.agregarFuncion(funcion1);
        cine.agregarFuncion(funcion2);

        // Iniciamos el menú interactivo
        cine.iniciarMenu();
    }
}