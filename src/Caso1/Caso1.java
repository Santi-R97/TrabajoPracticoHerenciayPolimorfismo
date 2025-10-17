// Nombre: Rodriguez Santiago Gabriel
package Caso1;

public class Caso1 {

    public static void main(String[] args) {
        Auto miAuto = new Auto("Fiat", "Cronos", 4);
        miAuto.mostrarInfo();   // Tarea: mostrar información completa

        // Polimorfismo + upcasting implícito
        Vehiculo v = miAuto;            // upcasting
        v.mostrarInfo();                // llama al override de Auto
    }

}
