package ar.edu.facultad.singleton.ejercicio02;

public final class DemoGestorConexion {
    private DemoGestorConexion() {}

    public static void ejecutar() {
        GestorConexion gestorA = GestorConexion.getInstancia();
        GestorConexion gestorB = GestorConexion.getInstancia();

        System.out.println("¿Misma instancia? " + (gestorA == gestorB));
        System.out.println(gestorA.consultar("SELECT * FROM productos"));
        gestorB.actualizar("UPDATE productos SET stock = stock + 1");
        System.out.println("Conectada: " + gestorA.estaConectada());
    }
}
