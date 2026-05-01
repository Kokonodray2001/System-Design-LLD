public class DocumentEditor {
    private Document document;
    private Persistance persistance;
    
    DocumentEditor(Document document , Persistance persistance){
        this.document = document;
        this.persistance = persistance;
    }

    public void addText(String text){
        document.addElements(new TextElement(text));
    }

    public void addImage(String imgPathString){
        document.addElements(new TextElement(imgPathString));
    }

    public void addNewLine(){
        document.addElements(new NewLineElement());
    }
    
    public void saveToFile(){
        persistance.save(document.render());
    }

    public void saveToDB(){
        persistance.save(document.render());
    }

}