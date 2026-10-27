package ar.edu.facultad.singleton.ejercicio03;

public final class DemoLogger {
    private DemoLogger() {}

    public static void ejecutar() {
        LoggerApp logger = LoggerApp.getInstancia();
        logger.info("Aplicación iniciada.");
        logger.warning("El almacenamiento disponible es bajo.");
        logger.error("Ocurrió un error simulado.");
    }
}
