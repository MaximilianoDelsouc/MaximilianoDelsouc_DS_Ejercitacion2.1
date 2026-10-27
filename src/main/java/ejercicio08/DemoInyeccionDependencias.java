package ar.edu.facultad.singleton.ejercicio08;

import java.math.BigDecimal;

public final class DemoInyeccionDependencias {
    private DemoInyeccionDependencias() {}

    public static void ejecutar() {
        PasarelaPagoSingleton instanciaUnica = PasarelaPagoSingleton.getInstancia();

        // La dependencia se proporciona desde el punto de composición.
        ServicioCompra servicio = new ServicioCompra(instanciaUnica);
        boolean aprobado = servicio.comprar("ORD-1001", new BigDecimal("1599.90"));

        System.out.println("Compra aprobada: " + aprobado);
        System.out.println("La clase ServicioCompra no invoca getInstancia() internamente.");
    }
}
