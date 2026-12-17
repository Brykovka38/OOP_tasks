public class DiagonalGenerator implements IGenerator {
    public String getName() { 
        return "Диагональная"; 
    }
    
    public long getElement(int i, int j, int size) {
        return i == j ? 1 + (long)(Math.random() * 99) : 0;
    }
}
