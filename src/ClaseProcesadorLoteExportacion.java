import java.util.List;

public class ClaseProcesadorLoteExportacion {

        public void procesarExportacionPDF(List<IExportablePDF> documentos) {
            for (IExportablePDF doc : documentos) {
                doc.exportarPDF();
            }
        }

        public void procesarExportacionJSON(List<IExportableJSON> documentos) {
            for (IExportableJSON doc : documentos) {
                doc.exportarJSON();
            }
        }

        public void procesarImpresion(List<IImprimible> documentos) {
            for (IImprimible doc : documentos) {
                doc.imprimir();
            }
        }

    }

