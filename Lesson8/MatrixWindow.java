import javax.swing.*;
import java.awt.*;

public class MatrixWindow extends JFrame {
    private final Matrix matrix = new Matrix();
    private final JComboBox<String> combo = new JComboBox<>();

    public MatrixWindow() {
        super("Генератор и анализатор матриц");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Тип матрицы:"));
        for (IGenerator generator : MatrixData.generators) combo.addItem(generator.getName());
        top.add(combo);
        JButton update = new JButton("Обновить");
        top.add(update);
        add(top, BorderLayout.NORTH);
        DisplayMatrixListener display = new DisplayMatrixListener();
        matrix.addListener(display);
        add(new JScrollPane(display), BorderLayout.CENTER);
        JPanel stats = new JPanel(new GridLayout(4, 1, 5, 5));
        stats.setBorder(BorderFactory.createTitledBorder("Характеристики"));
        AbstractTextMatrixListener[] listeners = {
            new CalculateMaxListener(), new CalculateSumListener(),
            new CalculateTraceListener(), new CalculateMinListener()
        };

        for (AbstractTextMatrixListener listener : listeners) {
            stats.add(listener);
            matrix.addListener(listener);
        }
        
        stats.setPreferredSize(new Dimension(165, 0));
        add(stats, BorderLayout.EAST);
        combo.addActionListener(e -> refresh());
        update.addActionListener(e -> refresh());
        refresh();
        setSize(780, 400);
        setLocationRelativeTo(null);
    }
    private void refresh() {
        matrix.setGenerator(MatrixData.generators[combo.getSelectedIndex()]);
        matrix.update();
    }
}
