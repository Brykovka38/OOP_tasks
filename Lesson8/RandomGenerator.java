public class RandomGenerator implements IGenerator {
    public String getName() { 
        return "Случайная"; 
    }
    
    public long getElement(int i, int j, int size) {
        return (long)(Math.random() * 100);
    }
}
