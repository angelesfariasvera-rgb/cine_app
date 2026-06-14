package service;

import model.Cliente;
import model.Funcion;
import model.Ticket;
import java.util.Scanner;

public class VentaService {

    public void cargarVentasPorTeclado(Funcion funcion, Cliente cliente) {
        Scanner scan = new Scanner(System.in);

        // Pedimos al usuario la cantidad de entradas a comprar
        System.out.print("Ingrese la cantidad de entradas: ");
        int entradas = scan.nextInt();

        // Actualizamos asientos disponibles y entradas vendidas en la función
        funcion.registrarEntradasVendidas(entradas);

        // Obtenemos el nombre de la película para asociarlo a cada ticket
        String nombrePeli = funcion.getPelicula().getNombre();

        for (int i = 0; i < entradas; i++) {
            // Calculamos un número de asiento ficticio basado en los disponibles
            int numeroAsiento = funcion.getAsientosDisponibles() + i + 1;
            int precio = 4500; // Precio estándar por ticket

            // Creamos el ticket
            Ticket nuevoTicket = new Ticket(nombrePeli, numeroAsiento, precio);

            // Asociamos el ticket tanto al cliente como a la función
            cliente.getEntradas().add(nuevoTicket);
            funcion.getTicketsDeLaFuncion().add(nuevoTicket);
        }

        System.out.println("¡Venta completada con éxito!");
        System.out.println(entradas + " entradas asignadas a " + cliente.getNombreApellido());
    }
}