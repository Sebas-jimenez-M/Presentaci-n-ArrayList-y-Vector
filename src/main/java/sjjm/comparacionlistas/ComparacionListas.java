/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package sjjm.comparacionlistas;

/**
 *
 * @author sebai
 */
import java.util.ArrayList;
import java.util.Vector;
import java.util.Iterator;

public class ComparacionListas {
    public static void main(String[] args) {

        // --- 1. Implementación de ArrayList ---
        // Recomendado para la mayoría de los casos (no es 'thread-safe')
        System.out.println("=== ArrayList ===");
        ArrayList<String> miArrayList = new ArrayList<>();

        // Agregar elementos
        miArrayList.add("Java");
        miArrayList.add("Python");
        miArrayList.add("C++");

        // Acceder a un elemento por índice
        System.out.println("Elemento en índice 1: " + miArrayList.get(1));

        // Recorrer la lista
        System.out.print("Contenido del ArrayList: ");
        for (String lenguaje : miArrayList) {
            System.out.print(lenguaje + " ");
        }
        System.out.println("\n");


        // --- 2. Implementación de Vector ---
        // Recomendado solo si necesitas sincronización (hilos múltiples)
        System.out.println("=== Vector ===");
        Vector<String> miVector = new Vector<>();

        // Agregar elementos (Vector tiene métodos legacy como addElement, pero add es estándar)
        miVector.add("Rojo");
        miVector.add("Verde");
        miVector.add("Azul");

        // Acceder a un elemento
        System.out.println("Elemento en índice 2: " + miVector.get(2));

        // Recorrer usando un Iterator (forma clásica)
        System.out.print("Contenido del Vector: ");
        Iterator<String> it = miVector.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();
    }
}
