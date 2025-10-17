// Nombre: Rodriguez Santiago Gabriel
package Caso4;

import java.util.ArrayList;

public class Caso4 {

    public static void main(String[] args) {
        ArrayList<Animal> animales = new ArrayList<>();

        animales.add(new Perro("Toby"));
        animales.add(new Gato("Michi"));
        animales.add(new Vaca("Lola"));

        System.out.println("Sonidos de los animales:\n");

        for (Animal a : animales) {
            a.describirAnimal();
            a.hacerSonido();   // Llamada polimórfica
            System.out.println();
        }
    }

}
