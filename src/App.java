import java.util.Arrays;

public class App {
    public static void main(String[] args) {
        ClaseReporteFinanciero reporte = new ClaseReporteFinanciero();
        ClaseDiplomaCertificado diploma = new ClaseDiplomaCertificado();
        ClaseLogAuditoria log = new ClaseLogAuditoria();

        ClaseProcesadorLoteExportacion procesador = new ClaseProcesadorLoteExportacion();

        System.out.println("=== Exportación PDF ===");
        procesador.procesarExportacionPDF(Arrays.asList(reporte, diploma));

        System.out.println("\n=== Exportación JSON ===");
        procesador.procesarExportacionJSON(Arrays.asList(log));

        System.out.println("\n=== Impresión ===");
        procesador.procesarImpresion(Arrays.asList(reporte, diploma));
    }
}
