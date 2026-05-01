public class Main {
    public static void main(String[] args) {
        DocumentEditor documentEditor;
        Document document = new Document();
        Persistance persistance = new SaveFile();

        documentEditor = new DocumentEditor(document, persistance);

        documentEditor.addText("hello");
        documentEditor.addNewLine();
        documentEditor.addImage("picture.jpg");
        documentEditor.addNewLine();
        documentEditor.addText("world");

        documentEditor.saveToFile();

    }
}
