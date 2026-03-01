// Q.3

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class ColorChangerGUI extends JFrame {
    private final JList<String> colorList;
    private final JButton changeColorButton;
    private final JPanel colorPanel;
    private final Map<String, Color> colorMap;
    public ColorChangerGUI() {

        setTitle("Color Changer GUI");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        colorMap = new HashMap<>();
        colorMap.put("Red", Color.RED);
        colorMap.put("Green", Color.GREEN);
        colorMap.put("Blue", Color.BLUE);
        colorMap.put("Yellow", Color.YELLOW);

        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        colorList = new JList<>(colors);
        colorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        colorList.setVisibleRowCount(4);
        changeColorButton = new JButton("Change Panel Color");
        changeColorButton.addActionListener(new ButtonClickListener());
        colorPanel = new JPanel();
        colorPanel.setBackground(Color.WHITE);
        colorPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setLayout(new BorderLayout());
        add(new JScrollPane(colorList), BorderLayout.WEST);
        add(colorPanel, BorderLayout.CENTER);
        add(changeColorButton, BorderLayout.SOUTH);
        setVisible(true);
    }

    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String selectedColorName = colorList.getSelectedValue();
            if (selectedColorName != null) {
                Color newColor = colorMap.get(selectedColorName);
                if (newColor != null) {
                    colorPanel.setBackground(newColor);
                }
            } else {
                JOptionPane.showMessageDialog(ColorChangerGUI.this, "Please select a color first.", "No Selection", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ColorChangerGUI();
            }
        });
    }
}
