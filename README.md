# 📄 Sistema de Exportación de Documentos

## Este proyecto demuestra la aplicación de los principios OCP (Open/Closed Principle) y ISP (Interface Segregation Principle) en Java.  

## Se implementa un sistema que permite manejar distintos tipos de documentos corporativos con diferentes formas de salida (PDF, JSON, impresión).

---

## 🎯 Objetivos
- Aplicar el **principio OCP**: abierto a extensión, cerrado a modificación.  
- Aplicar el **principio ISP**: dividir interfaces grandes en interfaces específicas.  

---

## 📂 Estructura del Proyecto
```plaintext
src/
├── App.java
│
├── ClaseReporteFinanciero.java
├── ClaseDiplomaCertificado.java
├── ClaseLogAuditoria.java
│
├── ClaseProcesadorLoteExportacion.java
│
├── IExportablePDF.java
├── IExportableJSON.java
└── IImprimible.java
