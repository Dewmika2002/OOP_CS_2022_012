package LW_07;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Q1 {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Registration Form");
        frame.setSize(900, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // ================= TITLE =================
        JLabel title = new JLabel("Registration Form", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));
        frame.add(title, BorderLayout.NORTH);

        // ================= MAIN PANEL =================
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ================= LEFT FORM PANEL =================
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel mobileLabel = new JLabel("Mobile:");
        JTextField mobileField = new JTextField();

        JLabel genderLabel = new JLabel("Gender:");
        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(male);
        genderPanel.add(female);

        JLabel dobLabel = new JLabel("DOB:");
        JComboBox<String> day = new JComboBox<>();
        JComboBox<String> month = new JComboBox<>();
        JComboBox<String> year = new JComboBox<>();

        for (int i = 1; i <= 31; i++) day.addItem(String.valueOf(i));
        String[] months = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        for (String m : months) month.addItem(m);
        for (int i = 1990; i <= 2025; i++) year.addItem(String.valueOf(i));

        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dobPanel.add(day);
        dobPanel.add(month);
        dobPanel.add(year);

        JLabel addressLabel = new JLabel("Address:");
        JTextArea addressArea = new JTextArea(3, 20);
        JScrollPane addressScroll = new JScrollPane(addressArea);

        JCheckBox terms = new JCheckBox("Accept Terms And Conditions");

        JButton submit = new JButton("Submit");
        JButton reset = new JButton("Reset");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(submit);
        buttonPanel.add(reset);

        formPanel.add(nameLabel);
        formPanel.add(nameField);

        formPanel.add(mobileLabel);
        formPanel.add(mobileField);

        formPanel.add(genderLabel);
        formPanel.add(genderPanel);

        formPanel.add(dobLabel);
        formPanel.add(dobPanel);

        formPanel.add(addressLabel);
        formPanel.add(addressScroll);

        formPanel.add(terms);
        formPanel.add(new JLabel());

        formPanel.add(submit);
        formPanel.add(reset);

        // ================= RIGHT OUTPUT PANEL =================
        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createTitledBorder("Details"));

        // ================= BUTTON ACTION =================
        submit.addActionListener(e -> {
            String gender = male.isSelected() ? "Male" : "Female";

            String output =
                    "Name : " + nameField.getText() + "\n" +
                            "Mobile : " + mobileField.getText() + "\n" +
                            "Gender : " + gender + "\n" +
                            "DOB : " + day.getSelectedItem() + " " +
                            month.getSelectedItem() + " " +
                            year.getSelectedItem() + "\n" +
                            "Address : " + addressArea.getText();

            outputArea.setText(output);
        });

        reset.addActionListener(e -> {
            nameField.setText("");
            mobileField.setText("");
            addressArea.setText("");
            genderGroup.clearSelection();
            outputArea.setText("");
        });

        mainPanel.add(formPanel);
        mainPanel.add(new JScrollPane(outputArea));

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
