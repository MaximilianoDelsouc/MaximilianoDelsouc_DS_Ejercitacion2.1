package ar.edu.facultad.singleton.ejercicio04;

public final class DemoCache {
    private DemoCache() {}

    public static void ejecutar() {
        CacheMemoria cache = CacheMemoria.getInstancia();
        cache.guardar("usuario:42", "Lucía");
        cache.guardar("usuario:73", "Mateo");

        System.out.println("usuario:42 = " + cache.obtener("usuario:42").orElse("No encontrado"));
        System.out.println("Existe usuario:73: " + cache.contiene("usuario:73"));
        System.out.println("Cantidad: " + cache.cantidad());

        cache.eliminar("usuario:73");
        System.out.println("Cantidad tras eliminar: " + cache.cantidad());
    }
}
