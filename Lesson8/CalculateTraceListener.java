public class CalculateTraceListener extends AbstractTextMatrixListener {
    private long value;

    protected void initialization(Matrix matrix) { 
        value = 0; 
    }

    protected void nextStep(Matrix matrix, int i, int j) { 
        if (i == j) 
            value += matrix.getValue(i, j); 
    }

    protected void finalization(Matrix matrix) { 
        setText("След: " + value); 
    }
}
