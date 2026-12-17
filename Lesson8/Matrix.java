import java.util.ArrayList;

public class Matrix {
    private final int size = 10;
    private final long[][] contents = new long[size][size];
    private IGenerator generator = new ZeroGenerator();
    private final ArrayList<IMatrixListener> listeners = new ArrayList<>();

    public int getSize() { 
        return size; 
    }

    public long getValue(int i, int j) { 
        return contents[i][j]; 
    }

    public void setGenerator(IGenerator generator) { 
        this.generator = generator; 
    }

    public void addListener(IMatrixListener listener) { 
        listeners.add(listener); 
    }

    public void removeListener(IMatrixListener listener) { 
        listeners.remove(listener); 
    }
    

    public void update() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                contents[i][j] = generator.getElement(i, j, size);
            }
        }
        for (IMatrixListener listener : new ArrayList<>(listeners)) {
            listener.matrixUpdated(this);
        }
    }
}
