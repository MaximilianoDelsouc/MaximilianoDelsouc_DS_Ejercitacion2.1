package ar.edu.facultad.singleton.ejercicio07;

public final class DemoImpresion {
    private DemoImpresion() {}

    public static void ejecutar() {
        ColaImpresion cola = ColaImpresion.getInstancia();
        cola.encolar("informe.pdf", "Ana");
        cola.encolar("factura.pdf", "Bruno");
        cola.encolar("trabajo.docx", "Carla");

        System.out.println("Pendientes: " + cola.cantidadPendiente());
        while (cola.cantidadPendiente() > 0) {
            cola.procesarSiguiente();
        }
        System.out.println("Pendientes al terminar: " + cola.cantidadPendiente());
    }
}
