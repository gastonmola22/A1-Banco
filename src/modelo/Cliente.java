package modelo;

import java.util.Objects;

public class Cliente {
    private final String Dni;
    private String nombre;
    private String apellido;

    public Cliente(String Dni, String nombre, String apellido) {
        this.Dni = Dni;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getDni() {
        return Dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(Dni, cliente.Dni);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(Dni);
    }

    @Override
    public String toString() {
        return nombre + " " + apellido+ "(DNI "+Dni+")";
    }
}
