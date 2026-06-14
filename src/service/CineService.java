package service;

import model.Cliente;
import model.Funcion;
import model.Ticket;
import java.util.ArrayList;
import java.util.Scanner;

public class CineService {

    // Lista de clientes registrados en el sistema
    ArrayList<Cliente> listaClientes = new ArrayList<>();
    // Lista de funciones (películas + horario) disponibles en cartelera
    ArrayList<Funcion> listaFunciones = new ArrayList<>();

    // Scanner para leer la entrada del usuario por consola
    Scanner sc = new Scanner(System.in);
    // Servicio encargado de procesar la venta de entradas
    VentaService ventaService = new VentaService();

    public void iniciarMenu() {

        int opcion;
        do {
            // Mostramos el menú principal
            System.out.println("""
                    ### Sistema de cine ###
                    1. Crear cliente
                    2. Ver cartelera
                    3. Vender entrada
                    4. Ver entradas del cliente
                    5. Salir
                    """);
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiamos el salto de línea pendiente del buffer

            switch (opcion) {
                case 1:
                    // Crear un nuevo cliente y agregarlo a la lista
                    System.out.print("Ingrese nombre del cliente: ");
                    String nombre = sc.nextLine();
                    Cliente nuevoCliente = new Cliente(nombre);
                    listaClientes.add(nuevoCliente);
                    System.out.println("Cliente ingresado con éxito.");
                    break;

                case 2:
                    // Mostrar todas las funciones (películas + horarios) en cartelera
                    System.out.println("--- PELÍCULAS EN CARTELERA ---");
                    for (Funcion f : listaFunciones) {
                        f.getPelicula().mostrarPeliculas();
                        System.out.println("Horario: " + f.getHorario() + " | Asientos Disponibles: " + f.getAsientosDisponibles());
                        System.out.println("-----------------------------------");
                    }
                    break;

                case 3:
                    // Vender entradas: requiere que existan funciones y clientes
                    if (!listaFunciones.isEmpty() && !listaClientes.isEmpty()) {

                        // Mostramos las funciones disponibles para elegir
                        System.out.println("--- SELECCIONE LA FUNCIÓN ---");
                        for (int i = 0; i < listaFunciones.size(); i++) {
                            Funcion f = listaFunciones.get(i);
                            System.out.println((i + 1) + ". " + f.getPelicula().getNombre() + " (Horario: " + f.getHorario() + ")");
                        }

                        System.out.print("Ingrese el número de la función: ");
                        int indiceFuncion = sc.nextInt() - 1; // Ajustamos a índice de lista (base 0)
                        sc.nextLine(); // Limpiamos el buffer

                        // Validamos que el índice ingresado exista en la lista
                        if (indiceFuncion >= 0 && indiceFuncion < listaFunciones.size()) {

                            Funcion funcionSeleccionada = listaFunciones.get(indiceFuncion);
                            Cliente clienteComprador = listaClientes.getFirst(); // Por ahora se usa el primer cliente registrado

                            // Delegamos la venta al servicio correspondiente
                            ventaService.cargarVentasPorTeclado(funcionSeleccionada, clienteComprador);

                        } else {
                            System.out.println("Opción de función inválida.");
                        }

                    } else if (listaClientes.isEmpty()) {
                        System.out.println("Error: Primero debes registrar un cliente en la opción 1.");
                    } else {
                        System.out.println("No hay funciones cargadas en cartelera.");
                    }
                    break;

                case 4:
                    // Mostrar las entradas compradas por el cliente
                    System.out.println("--- ENTRADAS DEL CLIENTE ---");
                    if (!listaClientes.isEmpty()) {
                        Cliente clienteActual = listaClientes.getFirst(); // Se toma el primer cliente registrado

                        if (!clienteActual.getEntradas().isEmpty()) {
                            System.out.println("Tickets de: " + clienteActual.getNombreApellido());

                            for (Ticket t : clienteActual.getEntradas()) {
                                t.mostrarEntrada();
                            }
                        } else {
                            System.out.println("El cliente " + clienteActual.getNombreApellido() + " aún no ha comprado entradas.");
                        }
                    } else {
                        System.out.println("Error: No hay clientes registrados en el sistema.");
                    }
                    break;
            }

        } while(opcion != 5);

        sc.close(); // Cerramos el Scanner al salir del menú
    }

    // Agrega una función (película + horario) a la cartelera
    public void agregarFuncion(Funcion funcion){
        this.listaFunciones.add(funcion);
    }
}