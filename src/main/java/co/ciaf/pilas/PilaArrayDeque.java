package co.ciaf.pilas;

import java.util.ArrayDeque;
import java.util.Deque;

public class PilaArrayDeque {
    public static void main(String[] args) {

        Deque<String> pila = new ArrayDeque<>();

        pila.push("A");
        pila.push("B");
        pila.push("C");

        System.out.println("Pila completa: " + pila);

        // Consultar el elemento en la cima
        System.out.println("Cima actual: " + pila.peek());

        // Eliminar elementos
        System.out.println("Sacando: " + pila.pop());
        System.out.println("Sacando: " + pila.pop());

        // Mostrar pila después de las extracciones
        System.out.println("Pila final: " + pila);

        // Verificar si está vacía
        System.out.println("¿Vacía?: " + pila.isEmpty());
    }
}
