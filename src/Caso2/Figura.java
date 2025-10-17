// Nombre: Rodriguez Santiago Gabriel
package Caso2;

public abstract class Figura {
    protected String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto
    public abstract double calcularArea();

    public String getNombre() {
        return nombre;
    }
}
