package view;

import model.*;

public class Main {
    public static void main(String[] args) {
        String content = "Conteúdo para operação de I/O";

        // Teste cada tipo de equipamento:
        Fax fax = new FaxMachine();
        Printer printer = new StandardPrinter();
        Scanner scanner = new SmartScanner();
        Xerox xerox = new SmartScanner(); // mesma classe implementa ambos
        MultiFunctionalPrinter mfp = new MultiFunctionalPrinter();

        System.out.println("=== TESTE FAX ===");
        fax.faxDocument(content);

        System.out.println("\n=== TESTE IMPRESSORA ===");
        printer.printDocument(content);

        System.out.println("\n=== TESTE SCANNER ===");
        scanner.scanDocument(content);

        System.out.println("\n=== TESTE XEROX ===");
        xerox.xeroxDocument(content);

        System.out.println("\n=== TESTE MULTIFUNCIONAL ===");
        mfp.printDocument(content);
        mfp.scanDocument(content);
        mfp.faxDocument(content);
        mfp.xeroxDocument(content);
    }
}