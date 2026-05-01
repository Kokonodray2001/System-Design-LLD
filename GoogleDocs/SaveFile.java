import java.io.BufferedWriter;
import java.io.FileWriter;

public class SaveFile implements Persistance{

    @Override
    public void save(String renderedString) {
        String saveString = renderedString;
        if(saveString.length() == 0) return;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("document.txt"))){
            writer.write(saveString);
            writer.flush();
            System.out.println("File saved successfully");
        } catch (Exception e) {
            System.out.println("Error writing file" + e.getMessage());
        }
    }
    
}
