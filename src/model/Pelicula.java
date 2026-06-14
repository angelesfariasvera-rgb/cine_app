package model;

import java.time.LocalTime;

public class Pelicula {
    protected String nombre;
    protected LocalTime duracion;

    public Pelicula(String nombre, LocalTime duracion) {
        this.nombre = nombre;
        this.duracion = duracion;
    }

    // Retorna el nombre de la película
    public String getNombre() {
        return this.nombre;
    }

    // Muestra en consola el nombre y duración de la película
    public void mostrarPeliculas() {
        System.out.println("Película: " + this.nombre + " . Duración: " + this.duracion);
    }
}