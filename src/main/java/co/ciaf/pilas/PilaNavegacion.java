package co.ciaf.pilas;

import java.util.*;

public class PilaNavegacion {
    public static void main(String[] args) {
        Deque<String> historial = new ArrayDeque<>();

        // El usuario visita pantallas
        historial.push("Inicio");
        historial.push("Perfil");
        historial.push("Configuración");

        System.out.println("Historial de navegación: " + historial);

        // Consultar la pantalla actual
        System.out.println("Pantalla actual: " + historial.peek());

        // El usuario presiona 'Atrás'
        System.out.println("Volviendo desde: " + historial.pop());
        System.out.println("Ahora está en: " + historial.peek());

        // El usuario va a una nueva pantalla
        historial.push("Mensajes");
        System.out.println("Nueva pantalla: " + historial.peek());

        // Mostrar historial final
        System.out.println("Historial final: " + historial);
    }
}
