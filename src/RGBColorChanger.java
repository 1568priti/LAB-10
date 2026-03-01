// Q.4

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RGBColorChanger extends JFrame {
    private JComboBox<Integer> redCombo;
    private JComboBox<Integer> greenCombo;
    private JComboBox<Integer> blueCombo;
    private JButton showButton;
    private JPanel colorPanel;
    public RGBColorChanger() {

        setTitle("RGB Color Changer");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        Integer[] values = new Integer[256];
        for (int i = 0; i <= 255; i++) {
            values[i] = i;
        }
        JLabel redLabel = new JLabel("Red");
        JLabel greenLabel = new JLabel("Green");
        JLabel blueLabel = new JLabel("Blue");
        redCombo = new JComboBox<>(values);
        greenCombo = new JComboBox<>(values);
        blueCombo = new JComboBox<>(values);

        showButton = new JButton("Show Output");
        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new GridLayout(3, 2, 10, 10));
        controlPanel.add(redLabel);
        controlPanel.add(redCombo);
        controlPanel.add(greenLabel);
        controlPanel.add(greenCombo);
        controlPanel.add(blueLabel);
        controlPanel.add(blueCombo);

        colorPanel = new JPanel();
        colorPanel.setBackground(Color.WHITE);
        showButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int r = (Integer) redCombo.getSelectedItem();
                int g = (Integer) greenCombo.getSelectedItem();
                int b = (Integer) blueCombo.getSelectedItem();
                Color selectedColor = new Color(r, g, b);
                colorPanel.setBackground(selectedColor);
            }
        });
        setLayout(new BorderLayout());
        add(controlPanel, BorderLayout.NORTH);
        add(colorPanel, BorderLayout.CENTER);
        add(showButton, BorderLayout.SOUTH);
        setVisible(true);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new RGBColorChanger();
            }
        });
    }
}