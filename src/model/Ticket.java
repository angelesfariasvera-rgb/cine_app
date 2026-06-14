package model;

public class Ticket {
    protected String pelicula;
    protected int asiento;
    int valor;

    public Ticket(String pelicula, int asiento, int valor) {
        this.pelicula = pelicula;
        this.asiento = asiento;
        this.valor = valor;
    }

    // Muestra en consola los datos de la entrada
    public void mostrarEntrada() {
        System.out.printf("Entrada para la película: %s. Asiento: %d. Precio: $%d.%n",
                this.pelicula, this.asiento, this.valor);
    }
}
