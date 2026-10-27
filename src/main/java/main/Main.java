package ar.edu.facultad.singleton.main;

import ar.edu.facultad.singleton.ejercicio01.DemoConfiguracion;
import ar.edu.facultad.singleton.ejercicio02.DemoGestorConexion;
import ar.edu.facultad.singleton.ejercicio03.DemoLogger;
import ar.edu.facultad.singleton.ejercicio04.DemoCache;
import ar.edu.facultad.singleton.ejercicio05.DemoHardware;
import ar.edu.facultad.singleton.ejercicio06.DemoTemas;
import ar.edu.facultad.singleton.ejercicio07.DemoImpresion;
import ar.edu.facultad.singleton.ejercicio08.DemoInyeccionDependencias;
import ar.edu.facultad.singleton.ejercicio09.DemoMetricas;
import ar.edu.facultad.singleton.ejercicio10.DemoAuditoria;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                mostrarMenu();
                System.out.print("Elegí un ejercicio (0 para salir): ");

                String entrada = scanner.nextLine().trim();
                int opcion;

                try {
                    opcion = Integer.parseInt(entrada);
                } catch (NumberFormatException ex) {
                    System.out.println("Ingresá un número válido.\n");
                    continue;
                }

                if (opcion == 0) {
                    System.out.println("Fin del programa.");
                    return;
                }

                System.out.println();
                switch (opcion) {
                    case 1 -> DemoConfiguracion.ejecutar();
                    case 2 -> DemoGestorConexion.ejecutar();
                    case 3 -> DemoLogger.ejecutar();
                    case 4 -> DemoCache.ejecutar();
                    case 5 -> DemoHardware.ejecutar();
                    case 6 -> DemoTemas.ejecutar();
                    case 7 -> DemoImpresion.ejecutar();
                    case 8 -> DemoInyeccionDependencias.ejecutar();
                    case 9 -> DemoMetricas.ejecutar();
                    case 10 -> DemoAuditoria.ejecutar();
                    default -> System.out.println("Opción inválida.");
                }
                System.out.println("\n----------------------------------------\n");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("=== EJERCICIOS DEL PATRÓN SINGLETON ===");
        System.out.println("1. Configuración inicial");
        System.out.println("2. Gestor de conexión a base de datos");
        System.out.println("3. Logger");
        System.out.println("4. Caché en memoria");
        System.out.println("5. Controlador de hardware");
        System.out.println("6. Gestor de temas visuales");
        System.out.println("7. Cola de impresión");
        System.out.println("8. Inyección de dependencias");
        System.out.println("9. Métricas de rendimiento");
        System.out.println("10. Auditoría de seguridad");
        System.out.println("0. Salir");
    }
}
