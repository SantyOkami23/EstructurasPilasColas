package co.ciaf.colas;

import java.util.ArrayDeque;
import java.util.Queue;

public class ColaArrayDeque {
    public static void main(String[] args) {
        Queue<String> cola = new ArrayDeque<>();

        // Agregar elementos
        cola.offer("Juan");
        cola.offer("Ana");
        cola.offer("Carlos");

        System.out.println("Cola completa: " + cola);

        // Consultar el primer elemento
        System.out.println("Primero en la cola: " + cola.peek());

        // Eliminar elementos (poll)
        System.out.println("Atendido: " + cola.poll());
        System.out.println("Atendido: " + cola.poll());

        // Mostrar cola actual
        System.out.println("Cola restante: " + cola);

        // Verificar si está vacía
        System.out.println("¿Vacía?: " + cola.isEmpty());
    }
}
