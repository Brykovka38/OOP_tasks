public class IdentityGenerator implements IGenerator {
    public String getName() { 
        return "Единичная"; 
    }
    
    public long getElement(int i, int j, int size) {
        return i == j ? 1 : 0;
    }
}
