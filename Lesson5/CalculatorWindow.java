import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;

import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class CalculatorWindow extends JFrame {
    public CalculatorWindow() {
     Calculator calc = new Calculator();
        JTextField first = new JTextField(15);
        JTextField second = new JTextField(15);
        JButton button = new JButton("Узнать ответ!");
        JLabel result = new JLabel("-");

        String[] operations = {
            "+",
            "-",
            "*",
            "/",
            "%"
        };
        JComboBox<String> comboBox = new JComboBox<>(operations);

        setLayout(new FlowLayout());
        add(new JLabel("Первое число:"));
        add(first);
        add(new JLabel("Арифметическая операция:"));
        add(comboBox);
        add(new JLabel("Второе число:"));
        add(second);
        add(button);
        add(new JLabel("Результат"));
        add(result);

        button.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(ActionEvent e) {
                String num1 = first.getText().trim();
                String num2 = second.getText().trim();
                String operation = (String) comboBox.getSelectedItem();

                try{
                    double a = Double.parseDouble(num1);
                    double b = Double.parseDouble(num2);

                    if ("+".equals(operation)) {                      
                        result.setText(String.valueOf((calc.addition(a, b))));
                    } else if ("-".equals(operation)) {                      
                        result.setText(String.valueOf((calc.subtraction(a, b))));
                    } else if ("*".equals(operation)) {                      
                        result.setText(String.valueOf((calc.multiplication(a, b))));
                    } else if ("/".equals(operation)) {                      
                        result.setText(String.valueOf((calc.division(a, b))));
                    } else if ("%".equals(operation)) {                      
                        result.setText(String.valueOf((calc.remainderOfDivision(a, b))));
                    }


                } catch (NumberFormatException f) {
                    JOptionPane.showMessageDialog(
                        CalculatorWindow.this, 
                        "Введите число!",
                        "Ошибка",
                        JOptionPane.ERROR_MESSAGE
                    );
                    result.setText("-");
                } catch (IllegalArgumentException f) {
                    JOptionPane.showMessageDialog(
                        CalculatorWindow.this, 
                        f.getMessage(),
                        "Ошибка",
                        JOptionPane.ERROR_MESSAGE
                    );
                    result.setText("-");
                }


            }
        });



        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(250, 300);
        setLocation(200, 150);
        setTitle("Калькулятор");

        setVisible(true);
    }    
    
}