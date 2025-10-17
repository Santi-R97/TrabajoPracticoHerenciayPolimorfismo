// Nombre: Rodriguez Santiago Gabriel
package Caso3;

public abstract class Empleado {
    protected String nombre;

    public Empleado(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Método abstracto
    public abstract double calcularSueldo();
}
