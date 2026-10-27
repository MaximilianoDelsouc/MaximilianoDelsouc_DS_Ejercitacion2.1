package ar.edu.facultad.singleton.ejercicio01;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton con inicialización diferida mediante la técnica Initialization-on-demand holder.
 */
public final class Configuracion {
    private final Properties propiedades = new Properties();

    private Configuracion() {
        try (InputStream entrada = Configuracion.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (entrada == null) {
                throw new IllegalStateException("No se encontró config.properties en el classpath.");
            }
            propiedades.load(entrada);
        } catch (IOException ex) {
            throw new IllegalStateException("No se pudo cargar la configuración.", ex);
        }
    }

    private static class Holder {
        private static final Configuracion INSTANCIA = new Configuracion();
    }

    public static Configuracion getInstancia() {
        return Holder.INSTANCIA;
    }

    public String obtener(String clave) {
        return propiedades.getProperty(clave);
    }

    public String obtener(String clave, String valorPorDefecto) {
        return propiedades.getProperty(clave, valorPorDefecto);
    }
}
