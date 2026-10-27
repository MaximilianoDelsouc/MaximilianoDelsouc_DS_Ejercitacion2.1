package ar.edu.facultad.singleton.ejercicio08;

import java.math.BigDecimal;

/**
 * Interfaz consumida por inyección de dependencias para facilitar pruebas.
 */
public interface PasarelaPago {
    boolean procesarPago(String referencia, BigDecimal importe);
}
