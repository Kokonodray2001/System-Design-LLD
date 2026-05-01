public class ImageElement implements DocElement {

    private String imgPath;
    ImageElement(String imgPath){
        this.imgPath = imgPath;
    }
    @Override
    public String render() {
        return "[Img : "+imgPath;

    }
    
}
