package ar.edu.facultad.singleton.ejercicio03;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class LoggerApp {
    public enum Nivel { INFO, WARNING, ERROR }

    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private LoggerApp() {}

    private static class Holder {
        private static final LoggerApp INSTANCIA = new LoggerApp();
    }

    public static LoggerApp getInstancia() {
        return Holder.INSTANCIA;
    }

    public synchronized void registrar(Nivel nivel, String mensaje) {
        String fecha = LocalDateTime.now().format(FORMATO);
        System.out.printf("[%s] [%s] %s%n", fecha, nivel, mensaje);
    }

    public void info(String mensaje) {
        registrar(Nivel.INFO, mensaje);
    }

    public void warning(String mensaje) {
        registrar(Nivel.WARNING, mensaje);
    }

    public void error(String mensaje) {
        registrar(Nivel.ERROR, mensaje);
    }
}
