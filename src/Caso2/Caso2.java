// Nombre: Rodriguez Santiago Gabriel
package Caso2;

public class Caso2 {

    public static void main(String[] args) {
        Figura[] figuras = new Figura[3];

        figuras[0] = new Circulo("Círculo 1", 5);
        figuras[1] = new Rectangulo("Rectángulo 1", 4, 6);
        figuras[2] = new Circulo("Círculo 2", 2.5);

        System.out.println("Áreas de las figuras:");
        for (Figura f : figuras) {
            System.out.println(f.getNombre() + ": " + f.calcularArea());
        }
    }

}
