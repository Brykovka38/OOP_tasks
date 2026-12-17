public class BorderGenerator implements IGenerator {
    public String getName() { 
        return "Случайные числа по краям"; 
    }
    
    public long getElement(int i, int j, int size) {
        return i == 0 || j == 0 || i == size - 1 || j == size - 1 ? (long)(Math.random() * 100) : 0;
    }
}
