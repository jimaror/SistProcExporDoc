public class ClaseReporteFinanciero implements IImprimible, IExportablePDF {

    @Override
    public void exportarPDF() {
        System.out.println("Exportando reporte financiero a PDF...");
    }

    @Override
    public void imprimir() {
        System.out.println("Imprimiendo reporte financiero...");
    }

}
