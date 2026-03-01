// Q.2

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleGUICalculator extends JFrame implements ActionListener {
    private JLabel label1, label2, label3;
    private JTextField field1, field2, resultField;
    private JButton addButton, subButton, mulButton, resetButton;
    private JPanel panel;
    public SimpleGUICalculator() {
        setTitle("GUI Calculator");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel(new GridLayout(4, 2, 10, 10));
        label1 = new JLabel("Enter the First Number:");
        field1 = new JTextField();
        label2 = new JLabel("Enter the Second Number:");
        field2 = new JTextField();
        label3 = new JLabel("Result:");
        resultField = new JTextField();
        resultField.setEditable(false);

        addButton = new JButton("Add");
        subButton = new JButton("Sub");
        mulButton = new JButton("Multiply");
        resetButton = new JButton("Reset");

        addButton.addActionListener(this);
        subButton.addActionListener(this);
        mulButton.addActionListener(this);
        resetButton.addActionListener(this);

        panel.add(label1);
        panel.add(field1);
        panel.add(label2);
        panel.add(field2);
        panel.add(label3);
        panel.add(resultField);
        panel.add(addButton);
        panel.add(subButton);
        panel.add(mulButton);
        panel.add(resetButton);
        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == resetButton) {
                field1.setText("");
                field2.setText("");
                resultField.setText("");
            } else {
                double num1 = Double.parseDouble(field1.getText());
                double num2 = Double.parseDouble(field2.getText());
                double result = 0;
                if (e.getSource() == addButton) {
                    result = num1 + num2;
                } else if (e.getSource() == subButton) {
                    result = num1 - num2;
                } else if (e.getSource() == mulButton) {
                    result = num1 * num2;
                }
                resultField.setText(String.valueOf(result));
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input! Please enter valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
            resultField.setText("");
        }
    }
    public static void main(String[] args) {
        new SimpleGUICalculator();
    }
}
