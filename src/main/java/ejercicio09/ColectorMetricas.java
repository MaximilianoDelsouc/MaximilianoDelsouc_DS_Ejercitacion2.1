package ar.edu.facultad.singleton.ejercicio09;

import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

/**
 * Contadores concurrentes con límite en el número de claves para evitar crecimiento ilimitado.
 */
public final class ColectorMetricas {
    private static final int MAX_METRICAS = 1000;

    private static final class Metrica {
        private final LongAdder contador = new LongAdder();
        private final LongAdder latenciaTotalMs = new LongAdder();
        private final LongAdder muestrasLatencia = new LongAdder();
    }

    private final ConcurrentHashMap<String, Metrica> metricas = new ConcurrentHashMap<>();

    private ColectorMetricas() {}

    private static class Holder {
        private static final ColectorMetricas INSTANCIA = new ColectorMetricas();
    }

    public static ColectorMetricas getInstancia() {
        return Holder.INSTANCIA;
    }

    public void incrementar(String nombre) {
        obtenerOCrear(nombre).contador.increment();
    }

    public void registrarLatencia(String nombre, long milisegundos) {
        if (milisegundos < 0) {
            throw new IllegalArgumentException("La latencia no puede ser negativa.");
        }
        Metrica metrica = obtenerOCrear(nombre);
        metrica.latenciaTotalMs.add(milisegundos);
        metrica.muestrasLatencia.increment();
        metrica.contador.increment();
    }

    private Metrica obtenerOCrear(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la métrica es obligatorio.");
        }

        Metrica existente = metricas.get(nombre);
        if (existente != null) {
            return existente;
        }

        // El bloqueo solo se usa al crear una clave nueva; las actualizaciones habituales
        // de contadores siguen usando estructuras concurrentes sin este bloqueo.
        synchronized (this) {
            existente = metricas.get(nombre);
            if (existente != null) {
                return existente;
            }

            if (metricas.size() >= MAX_METRICAS) {
                String claveAEliminar = metricas.keys().nextElement();
                metricas.remove(claveAEliminar);
            }

            Metrica nueva = new Metrica();
            metricas.put(nombre, nueva);
            return nueva;
        }
    }

    public Map<String, String> exportarResumen() {
        Map<String, String> resumen = new TreeMap<>();
        metricas.forEach((nombre, metrica) -> {
            long muestras = metrica.muestrasLatencia.sum();
            String latenciaPromedio = muestras == 0
                    ? "N/D"
                    : String.format(java.util.Locale.US, "%.2f",
                            (double) metrica.latenciaTotalMs.sum() / muestras);
            resumen.put(nombre, "operaciones=" + metrica.contador.sum()
                    + ", latenciaPromedioMs=" + latenciaPromedio);
        });
        return Map.copyOf(resumen);
    }

    public void limpiar() {
        metricas.clear();
    }
}
