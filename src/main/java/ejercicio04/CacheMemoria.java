package ar.edu.facultad.singleton.ejercicio04;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Caché genérica con inicialización diferida y acceso concurrente.
 */
public final class CacheMemoria {
    private final Map<String, Object> datos = new ConcurrentHashMap<>();

    private CacheMemoria() {}

    private static class Holder {
        private static final CacheMemoria INSTANCIA = new CacheMemoria();
    }

    public static CacheMemoria getInstancia() {
        return Holder.INSTANCIA;
    }

    public void guardar(String clave, Object valor) {
        validarClave(clave);
        if (valor == null) {
            throw new IllegalArgumentException("El valor no puede ser null.");
        }
        datos.put(clave, valor);
    }

    public Optional<Object> obtener(String clave) {
        validarClave(clave);
        return Optional.ofNullable(datos.get(clave));
    }

    public boolean contiene(String clave) {
        validarClave(clave);
        return datos.containsKey(clave);
    }

    public boolean eliminar(String clave) {
        validarClave(clave);
        return datos.remove(clave) != null;
    }

    public int cantidad() {
        return datos.size();
    }

    public void limpiar() {
        datos.clear();
    }

    private void validarClave(String clave) {
        if (clave == null || clave.isBlank()) {
            throw new IllegalArgumentException("La clave no puede estar vacía.");
        }
    }
}
