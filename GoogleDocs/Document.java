import java.util.ArrayList;
import java.util.List;

public class Document {
    List<DocElement>docs;
    Document(){
        docs = new ArrayList<>();
    }
    public void addElements(DocElement element){
        docs.add(element);
    }
    public String render(){
        String str = "";
        for(DocElement doc : docs){
            str += doc.render();
        }
        return str;
    } 
}
