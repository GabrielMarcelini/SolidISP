package model;

public class FaxMachine implements Fax {

    @Override
    public void faxDocument(String content) {
        System.out.println("FAX: Enviando documento por fax:\n" + content);
    }
}
