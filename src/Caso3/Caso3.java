// Nombre: Rodriguez Santiago Gabriel
package Caso3;

import java.util.ArrayList;

public class Caso3 {

    public static void main(String[] args) {
        ArrayList<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoPlanta("María", 200000, 25000));
        empleados.add(new EmpleadoTemporal("Juan", 20, 8000));
        empleados.add(new EmpleadoPlanta("Lucía", 230000, 30000));
        empleados.add(new EmpleadoTemporal("Pedro", 15, 7500));

        System.out.println("Cálculo de sueldos:\n");

        for (Empleado e : empleados) {
            System.out.println(e.getNombre() + " → Sueldo: $" + e.calcularSueldo());

            // Clasificación usando instanceof
            if (e instanceof EmpleadoPlanta) {
                System.out.println("   Tipo: Empleado de Planta\n");
            } else if (e instanceof EmpleadoTemporal) {
                System.out.println("   Tipo: Empleado Temporal\n");
            }
        }
    }

}
