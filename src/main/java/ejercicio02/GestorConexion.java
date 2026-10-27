package ar.edu.facultad.singleton.ejercicio02;

/**
 * Simula una conexión física. No abre una base de datos real.
 */
public final class GestorConexion {
    private boolean conectada;

    private GestorConexion() {
        abrirConexion();
    }

    private static class Holder {
        private static final GestorConexion INSTANCIA = new GestorConexion();
    }

    public static GestorConexion getInstancia() {
        return Holder.INSTANCIA;
    }

    private synchronized void abrirConexion() {
        if (!conectada) {
            conectada = true;
            System.out.println("[DB] Conexión física simulada establecida.");
        }
    }

    public synchronized boolean estaConectada() {
        return conectada;
    }

    public synchronized String consultar(String consulta) {
        verificarConexion();
        return "[DB] Consulta simulada ejecutada: " + consulta;
    }

    public synchronized int actualizar(String sentencia) {
        verificarConexion();
        System.out.println("[DB] Actualización simulada ejecutada: " + sentencia);
        return 1;
    }

    public synchronized void cerrarConexion() {
        if (conectada) {
            conectada = false;
            System.out.println("[DB] Conexión simulada cerrada.");
        }
    }

    public synchronized void reconectar() {
        abrirConexion();
    }

    private void verificarConexion() {
        if (!conectada) {
            throw new IllegalStateException("La conexión está cerrada.");
        }
    }
}
