public class TextElement implements DocElement {

    private String text;
    TextElement(String text){
        this.text = text;
    }
    @Override
    public String render() {
        return text;
    }
    
}
