package ar.edu.facultad.singleton.ejercicio06;

public final class DemoTemas {
    private DemoTemas() {}

    public static void ejecutar() {
        GestorTemas gestor = GestorTemas.getInstancia();
        System.out.println("Tema inicial: " + gestor.getTemaActual());
        gestor.cambiarTema(GestorTemas.Tema.OSCURO);
        System.out.println("Tema actualizado: " + gestor.getTemaActual());
        System.out.println("Color de fondo: " + gestor.getColorFondo());
        System.out.println("Color de texto: " + gestor.getColorTexto());
    }
}
