package ar.edu.facultad.singleton.ejercicio10;

public final class DemoAuditoria {
    private DemoAuditoria() {}

    public static void ejecutar() {
        AuditorSeguridad auditor = AuditorSeguridad.INSTANCIA;
        auditor.registrar("SES-001", "operador01", "INICIO_SESION", "Inicio correcto");
        auditor.registrar("SES-001", "operador01", "CAMBIO_PERMISO", "Se asignó rol lector");
        auditor.registrar("SES-002", "operador02", "TRANSFERENCIA", "Importe simulado: 500");

        System.out.println("Cantidad de eventos: " + auditor.cantidadRegistros());
        System.out.println("Traza de auditoría:");
        auditor.obtenerTrazaCompleta().forEach(System.out::println);
    }
}
