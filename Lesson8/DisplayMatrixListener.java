import javax.swing.JTextArea;
import java.awt.Font;

public class DisplayMatrixListener extends JTextArea implements IMatrixListener {
    public DisplayMatrixListener() {
        setEditable(false);
        setFont(new Font(Font.MONOSPACED, Font.PLAIN, 22));
    }
    
    public void matrixUpdated(Matrix matrix) {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < matrix.getSize(); i++) {
            for (int j = 0; j < matrix.getSize(); j++) {
                text.append(String.format("%4d", matrix.getValue(i, j)));
            }
            text.append("\n");
        }
        setText(text.toString());
    }
}
