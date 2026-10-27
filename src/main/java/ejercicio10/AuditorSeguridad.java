package ar.edu.facultad.singleton.ejercicio10;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Singleton enum: evita la creación de instancias adicionales mediante mecanismos ordinarios
 * de reflexión y serialización. Los eventos son inmutables y la lista se protege con synchronized.
 */
public enum AuditorSeguridad {
    INSTANCIA;

    private final AtomicLong secuencia = new AtomicLong();
    private final List<EventoAuditoria> eventos = new ArrayList<>();

    public synchronized EventoAuditoria registrar(String idSesion, String operador,
                                                   String accion, String detalle) {
        if (idSesion == null || idSesion.isBlank()
                || operador == null || operador.isBlank()
                || accion == null || accion.isBlank()) {
            throw new IllegalArgumentException("Sesión, operador y acción son obligatorios.");
        }

        EventoAuditoria evento = new EventoAuditoria(
                secuencia.incrementAndGet(),
                Instant.now(),
                idSesion,
                operador,
                accion,
                detalle == null ? "" : detalle
        );
        eventos.add(evento);
        return evento;
    }

    public synchronized int cantidadRegistros() {
        return eventos.size();
    }

    public synchronized List<EventoAuditoria> obtenerTrazaCompleta() {
        return Collections.unmodifiableList(new ArrayList<>(eventos));
    }

    public static final class EventoAuditoria {
        private final long numero;
        private final Instant instante;
        private final String idSesion;
        private final String operador;
        private final String accion;
        private final String detalle;

        private EventoAuditoria(long numero, Instant instante, String idSesion,
                                String operador, String accion, String detalle) {
            this.numero = numero;
            this.instante = instante;
            this.idSesion = idSesion;
            this.operador = operador;
            this.accion = accion;
            this.detalle = detalle;
        }

        public long getNumero() { return numero; }
        public Instant getInstante() { return instante; }
        public String getIdSesion() { return idSesion; }
        public String getOperador() { return operador; }
        public String getAccion() { return accion; }
        public String getDetalle() { return detalle; }

        @Override
        public String toString() {
            return "#" + numero + " [" + instante + "] sesión=" + idSesion
                    + ", operador=" + operador + ", acción=" + accion
                    + (detalle.isBlank() ? "" : ", detalle=" + detalle);
        }
    }
}
