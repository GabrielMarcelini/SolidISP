package model;

public class SmartScanner implements Scanner, Xerox {

    @Override
    public void scanDocument(String content) {
        System.out.println("SC: Digitalizando documento:\n" + content);
    }

    @Override
    public void xeroxDocument(String content) {
        System.out.println("SC: Realizando xerox do documento:\n" + content);
    }
}
