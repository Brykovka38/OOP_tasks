public class CalculateMaxListener extends AbstractTextMatrixListener {
    private long value;

    protected void initialization(Matrix matrix) { 
        value = matrix.getValue(0, 0); 
    }

    protected void nextStep(Matrix matrix, int i, int j) { 
        value = Math.max(value, matrix.getValue(i, j)); 
    }

    protected void finalization(Matrix matrix) { 
        setText("Максимум: " + value); 
    }
}
