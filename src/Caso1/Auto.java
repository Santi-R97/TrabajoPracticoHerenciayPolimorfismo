// Nombre: Rodriguez Santiago Gabriel
package Caso1;

public class Auto extends Vehiculo {
    private int cantidadPuertas;

    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo);    // uso de super para inicializar la superclase
        this.cantidadPuertas = cantidadPuertas;
    }

    public int getCantidadPuertas() { return cantidadPuertas; }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto: " + marca + " " + modelo + " - Puertas: " + cantidadPuertas);
    }
}
