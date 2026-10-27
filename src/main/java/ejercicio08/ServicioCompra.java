package ar.edu.facultad.singleton.ejercicio08;

import java.math.BigDecimal;

/**
 * El consumidor recibe una abstracción por constructor y no busca globalmente el Singleton.
 */
public final class ServicioCompra {
    private final PasarelaPago pasarelaPago;

    public ServicioCompra(PasarelaPago pasarelaPago) {
        if (pasarelaPago == null) {
            throw new IllegalArgumentException("La pasarela de pago es obligatoria.");
        }
        this.pasarelaPago = pasarelaPago;
    }

    public boolean comprar(String referencia, BigDecimal importe) {
        return pasarelaPago.procesarPago(referencia, importe);
    }
}
