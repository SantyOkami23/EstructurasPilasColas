package co.ciaf.colas;

import java.util.*;

public class ColaBanco {
    public static void main(String[] args) {
        Queue<String> filaBanco = new ArrayDeque<>();

        // Llegan personas a la fila
        filaBanco.offer("Cliente 1: Juan");
        filaBanco.offer("Cliente 2: Ana");
        filaBanco.offer("Cliente 3: Carlos");

        System.out.println("Fila actual: " + filaBanco);

        // El cajero atiende al primer cliente
        System.out.println("Atendiendo a: " + filaBanco.poll());

        // Llega un nuevo cliente
        filaBanco.offer("Cliente 4: María");
        System.out.println("Fila actualizada: " + filaBanco);

        // Atiende al siguiente
        System.out.println("Atendiendo a: " + filaBanco.poll());

        // Consultar quién es el próximo sin atenderlo
        System.out.println("Siguiente en la fila: " + filaBanco.peek());

        // Mostrar estado final de la fila
        System.out.println("Fila final: " + filaBanco);
    }
}
