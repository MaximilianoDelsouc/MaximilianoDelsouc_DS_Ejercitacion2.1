package ar.edu.facultad.singleton.ejercicio05;

public final class DemoHardware {
    private DemoHardware() {}

    public static void ejecutar() {
        ControladorHardware controlador = ControladorHardware.INSTANCIA;
        System.out.println("Disponible: " + controlador.estaDisponible());
        controlador.enviarComando("MOVER_BRAZO");
        System.out.println("Estado: " + controlador.leerEstado());

        controlador.establecerDisponible(false);
        System.out.println("Disponible luego del cambio: " + controlador.estaDisponible());
    }
}
