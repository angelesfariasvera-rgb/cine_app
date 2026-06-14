package model;

import java.util.ArrayList;

public class Cliente extends Persona {

    // Lista de tickets/entradas compradas por el cliente
    ArrayList<Ticket> entradas = new ArrayList<>();

    public Cliente(String nombreApellido) {
        super(nombreApellido);
    }

    // Retorna la lista de entradas del cliente
    public ArrayList<Ticket> getEntradas() {
        return this.entradas;
    }
}