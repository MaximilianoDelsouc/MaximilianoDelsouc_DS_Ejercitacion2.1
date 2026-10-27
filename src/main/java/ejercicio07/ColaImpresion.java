package ar.edu.facultad.singleton.ejercicio07;

import java.time.LocalDateTime;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public final class ColaImpresion {
    public static final class TrabajoImpresion {
        private final String nombreArchivo;
        private final String autor;
        private final LocalDateTime fechaSolicitud;

        private TrabajoImpresion(String nombreArchivo, String autor) {
            this.nombreArchivo = nombreArchivo;
            this.autor = autor;
            this.fechaSolicitud = LocalDateTime.now();
        }

        public String getNombreArchivo() { return nombreArchivo; }
        public String getAutor() { return autor; }
        public LocalDateTime getFechaSolicitud() { return fechaSolicitud; }
    }

    private final BlockingQueue<TrabajoImpresion> cola = new LinkedBlockingQueue<>();

    private ColaImpresion() {}

    private static class Holder {
        private static final ColaImpresion INSTANCIA = new ColaImpresion();
    }

    public static ColaImpresion getInstancia() {
        return Holder.INSTANCIA;
    }

    public void encolar(String nombreArchivo, String autor) {
        if (nombreArchivo == null || nombreArchivo.isBlank()
                || autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El archivo y el autor son obligatorios.");
        }
        cola.add(new TrabajoImpresion(nombreArchivo, autor));
        System.out.println("Trabajo encolado: " + nombreArchivo + " (" + autor + ")");
    }

    public synchronized TrabajoImpresion procesarSiguiente() {
        TrabajoImpresion trabajo = cola.poll();
        if (trabajo != null) {
            System.out.printf("Imprimiendo %s, solicitado por %s... LISTO%n",
                    trabajo.getNombreArchivo(), trabajo.getAutor());
        }
        return trabajo;
    }

    public int cantidadPendiente() {
        return cola.size();
    }
}
