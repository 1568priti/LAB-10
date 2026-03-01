// Q.1

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegistrationForm extends JFrame implements ActionListener {
    private JLabel titleLabel, nameLabel, addressLabel, genderLabel, subscribeLabel, imageLabel;
    private JTextField nameField;
    private JTextArea addressArea;
    private JRadioButton maleButton, femaleButton;
    private ButtonGroup genderGroup;
    private JCheckBox subscribeCheckBox;
    private JButton submitButton, clearButton;
    private JPanel mainPanel;

    public RegistrationForm() {
        setTitle("User Registration Form");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        ImageIcon userIcon = new ImageIcon("user_icon.png");
        imageLabel = new JLabel(userIcon);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(imageLabel, gbc);

        titleLabel = new JLabel("Registration Form", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);

        nameLabel = new JLabel("Name:");
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        mainPanel.add(nameLabel, gbc);

        nameField = new JTextField(20);
        gbc.gridx = 1;
        mainPanel.add(nameField, gbc);

        addressLabel = new JLabel("Address:");
        gbc.gridy = 3;
        gbc.gridx = 0;
        mainPanel.add(addressLabel, gbc);

        addressArea = new JTextArea(4, 20);
        JScrollPane scrollPane = new JScrollPane(addressArea);
        gbc.gridx = 1;
        mainPanel.add(scrollPane, gbc);

        genderLabel = new JLabel("Gender:");
        gbc.gridy = 4;
        gbc.gridx = 0;
        mainPanel.add(genderLabel, gbc);

        JPanel genderPanel = new JPanel();
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        gbc.gridx = 1;
        mainPanel.add(genderPanel, gbc);

        subscribeLabel = new JLabel("Subscribe to newsletter:");
        gbc.gridy = 5;
        gbc.gridx = 0;
        mainPanel.add(subscribeLabel, gbc);
        subscribeCheckBox = new JCheckBox();
        gbc.gridx = 1;
        mainPanel.add(subscribeCheckBox, gbc);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);
        gbc.gridy = 6;
        gbc.gridx = 0;
        mainPanel.add(submitButton, gbc);

        clearButton = new JButton("Clear");
        clearButton.addActionListener(this);
        gbc.gridx = 1;
        mainPanel.add(clearButton, gbc);
        add(mainPanel);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitButton) {
            String name = nameField.getText();
            String address = addressArea.getText();
            String gender = maleButton.isSelected() ? "Male" : (femaleButton.isSelected() ? "Female" : "N/A");
            boolean subscribed = subscribeCheckBox.isSelected();

            JOptionPane.showMessageDialog(this,
                    "Name: " + name + "\n" +
                            "Address: " + address + "\n" +
                            "Gender: " + gender + "\n" +
                            "Subscribed: " + subscribed,
                    "Registration Success",
                    JOptionPane.INFORMATION_MESSAGE);
        } else if (e.getSource() == clearButton) {
            nameField.setText("");
            addressArea.setText("");
            genderGroup.clearSelection();
            subscribeCheckBox.setSelected(false);
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new RegistrationForm();
            }
        });
    }
}
