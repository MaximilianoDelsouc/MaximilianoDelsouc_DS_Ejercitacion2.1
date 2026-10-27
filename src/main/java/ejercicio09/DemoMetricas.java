package ar.edu.facultad.singleton.ejercicio09;

public final class DemoMetricas {
    private DemoMetricas() {}

    public static void ejecutar() {
        ColectorMetricas metricas = ColectorMetricas.getInstancia();
        metricas.incrementar("peticiones.http");
        metricas.incrementar("peticiones.http");
        metricas.registrarLatencia("consulta.productos", 45);
        metricas.registrarLatencia("consulta.productos", 55);

        System.out.println("Resumen de métricas:");
        metricas.exportarResumen().forEach((nombre, valor) ->
                System.out.println(" - " + nombre + ": " + valor));
    }
}
