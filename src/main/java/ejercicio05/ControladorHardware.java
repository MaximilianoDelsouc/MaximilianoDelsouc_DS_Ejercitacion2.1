package ar.edu.facultad.singleton.ejercicio05;

/**
 * Singleton enum: protege frente a duplicación ordinaria y a la serialización.
 * El dispositivo es simulado; no se accede a un puerto físico.
 */
public enum ControladorHardware {
    INSTANCIA;

    private boolean disponible = true;
    private String estado = "LISTO";

    public synchronized boolean estaDisponible() {
        return disponible;
    }

    public synchronized void establecerDisponible(boolean disponible) {
        this.disponible = disponible;
        estado = disponible ? "LISTO" : "NO DISPONIBLE";
    }

    public synchronized void enviarComando(String comando) {
        if (!disponible) {
            throw new IllegalStateException("El dispositivo no está disponible.");
        }
        if (comando == null || comando.isBlank()) {
            throw new IllegalArgumentException("El comando no puede estar vacío.");
        }
        estado = "COMANDO EJECUTADO: " + comando;
        System.out.println("[HARDWARE] " + estado);
    }

    public synchronized String leerEstado() {
        return estado;
    }
}
