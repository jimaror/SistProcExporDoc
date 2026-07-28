public class ClaseDiplomaCertificado implements IImprimible, IExportablePDF {
  @Override
    public void imprimir() {
        System.out.println("Imprimiendo diploma certificado...");
    }

    @Override
    public void exportarPDF() {
        System.out.println("Exportando diploma certificado a PDF...");
    }

}
