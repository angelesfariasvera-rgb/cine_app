package model;

public abstract class Persona {

    // Nombre completo de la persona
    protected String nombreApellido;

    public Persona(String nombreApellido) {
        this.nombreApellido = nombreApellido;
    }

    // Retorna el nombre completo
    public String getNombreApellido() {
        return this.nombreApellido;
    }
}