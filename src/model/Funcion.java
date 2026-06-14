package model;

import java.time.LocalTime;
import java.util.ArrayList;

public class Funcion {
    // Datos protegidos
    protected Pelicula pelicula;
    protected LocalTime horario;
    protected int capacidadSala;
    protected int asientosDisponibles;
    protected int entradasVendidas;

    // Lista de tickets vendidos para esta función
    ArrayList<Ticket> ticketsDeLaFuncion = new ArrayList<>();

    public Funcion(Pelicula pelicula, LocalTime horario) {
        this.pelicula = pelicula;
        this.horario = horario;
        this.capacidadSala = 50; // Capacidad fija de la sala
        this.asientosDisponibles = capacidadSala; // Al inicio, todos los asientos están disponibles
        this.entradasVendidas = 0;
    }

    // Retorna la película asociada a esta función
    public Pelicula getPelicula() {
        return this.pelicula;
    }

    // Retorna el horario de la función
    public LocalTime getHorario() {
        return this.horario;
    }

    // Retorna la cantidad de asientos disponibles
    public int getAsientosDisponibles() {
        return this.asientosDisponibles;
    }

    // Retorna la lista de tickets vendidos para esta función
    public ArrayList<Ticket> getTicketsDeLaFuncion() {
        return this.ticketsDeLaFuncion;
    }

    // Actualiza la cantidad de entradas vendidas y recalcula los asientos disponibles
    public void registrarEntradasVendidas(int cantidadACargar) {
        this.entradasVendidas = cantidadACargar;
        this.asientosDisponibles = this.capacidadSala - cantidadACargar;
    }
}
