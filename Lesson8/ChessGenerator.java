public class ChessGenerator implements IGenerator {
    public String getName() { 
        return "Шахматная"; 
    }

    public long getElement(int i, int j, int size) {
        return (i + j) % 2;
    }
}
