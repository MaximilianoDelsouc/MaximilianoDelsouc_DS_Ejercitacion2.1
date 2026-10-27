package ar.edu.facultad.singleton.ejercicio01;

public final class DemoConfiguracion {
    private DemoConfiguracion() {}

    public static void ejecutar() {
        Configuracion a = Configuracion.getInstancia();
        Configuracion b = Configuracion.getInstancia();

        System.out.println("Nombre: " + a.obtener("app.nombre"));
        System.out.println("Versión: " + a.obtener("app.version"));
        System.out.println("Modo: " + a.obtener("app.modo"));
        System.out.println("¿Misma instancia? " + (a == b));
    }
}
