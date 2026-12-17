public class ZeroGenerator implements IGenerator {
    public String getName() { 
        return "Нулевая"; 
    }
    
    public long getElement(int i, int j, int size) {
        return 0;
    }
}
