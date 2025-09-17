package StudentFormatting.Entities;

import java.util.Objects;

public abstract class Persona {

    private String nombre;
    private String dni;

    public Persona() {
    }

    protected Persona(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Persona persona = (Persona) o;
        return Objects.equals(nombre, persona.nombre) && Objects.equals(dni, persona.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, dni);
    }

    @Override
    public String toString() {
        return "Nombre:'" + nombre +
                "DNI:" + dni;
    }




}
