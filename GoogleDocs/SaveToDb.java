public class SaveToDb implements Persistance {

    @Override
    public void save(String renderString) {
        System.out.println("document saved in DB"+renderString);
    }
    
}
