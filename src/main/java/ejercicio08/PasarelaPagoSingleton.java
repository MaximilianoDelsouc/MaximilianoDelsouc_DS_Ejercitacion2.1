package ar.edu.facultad.singleton.ejercicio08;

import java.math.BigDecimal;

public final class PasarelaPagoSingleton implements PasarelaPago {
    private PasarelaPagoSingleton() {}

    private static class Holder {
        private static final PasarelaPagoSingleton INSTANCIA = new PasarelaPagoSingleton();
    }

    public static PasarelaPagoSingleton getInstancia() {
        return Holder.INSTANCIA;
    }

    @Override
    public boolean procesarPago(String referencia, BigDecimal importe) {
        if (referencia == null || referencia.isBlank() || importe == null
                || importe.signum() <= 0) {
            return false;
        }
        System.out.printf("[PAGO] Pago simulado aprobado. Ref.: %s, importe: %s%n",
                referencia, importe.toPlainString());
        return true;
    }
}
