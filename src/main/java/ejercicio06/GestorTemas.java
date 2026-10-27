package ar.edu.facultad.singleton.ejercicio06;

import java.awt.Color;

public final class GestorTemas {
    public enum Tema { CLARO, OSCURO }

    private Tema temaActual = Tema.CLARO;

    private GestorTemas() {}

    private static class Holder {
        private static final GestorTemas INSTANCIA = new GestorTemas();
    }

    public static GestorTemas getInstancia() {
        return Holder.INSTANCIA;
    }

    public synchronized Tema getTemaActual() {
        return temaActual;
    }

    public synchronized void cambiarTema(Tema nuevoTema) {
        if (nuevoTema == null) {
            throw new IllegalArgumentException("El tema no puede ser null.");
        }
        temaActual = nuevoTema;
    }

    public synchronized Color getColorFondo() {
        return temaActual == Tema.CLARO ? Color.WHITE : new Color(45, 45, 48);
    }

    public synchronized Color getColorTexto() {
        return temaActual == Tema.CLARO ? Color.BLACK : new Color(240, 240, 240);
    }
}
