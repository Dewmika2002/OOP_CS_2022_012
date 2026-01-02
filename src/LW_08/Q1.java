package LW_08;

import javax.swing.*;
import java.awt.*;

public class Q1 extends JFrame {

    public Q1() {
        setTitle("Registration Form");
        setSize(420, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Sign Up");
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(Color.BLUE);
        title.setBounds(160, 20, 200, 30);
        panel.add(title);

        JLabel nameLbl = new JLabel("Name");
        nameLbl.setBounds(30, 70, 100, 25);
        panel.add(nameLbl);

        JTextField nameField = new JTextField();
        nameField.setBounds(130, 70, 200, 25);
        panel.add(nameField);

        JLabel emailLbl = new JLabel("Email");
        emailLbl.setBounds(30, 110, 100, 25);
        panel.add(emailLbl);

        JTextField emailField = new JTextField();
        emailField.setBounds(130, 110, 200, 25);
        panel.add(emailField);

        JLabel genderLbl = new JLabel("Gender");
        genderLbl.setBounds(30, 150, 100, 25);
        panel.add(genderLbl);

        JRadioButton male = new JRadioButton("Male");
        JRadioButton female = new JRadioButton("Female");
        male.setBounds(130, 150, 70, 25);
        female.setBounds(210, 150, 80, 25);
        male.setBackground(Color.WHITE);
        female.setBackground(Color.WHITE);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        panel.add(male);
        panel.add(female);

        JLabel dobLbl = new JLabel("Birthday");
        dobLbl.setBounds(30, 190, 100, 25);
        panel.add(dobLbl);

        String[] days = new String[31];
        for (int i = 1; i <= 31; i++) days[i - 1] = String.valueOf(i);

        JComboBox<String> dayBox = new JComboBox<>(days);
        dayBox.setBounds(130, 190, 50, 25);

        String[] months = {
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        };

        JComboBox<String> monthBox = new JComboBox<>(months);
        monthBox.setBounds(190, 190, 90, 25);

        String[] years = new String[60];
        int y = 1965;
        for (int i = 0; i < 60; i++) {
            years[i] = String.valueOf(y++);
        }

        JComboBox<String> yearBox = new JComboBox<>(years);
        yearBox.setBounds(290, 190, 70, 25);

        panel.add(dayBox);
        panel.add(monthBox);
        panel.add(yearBox);

        JLabel passLbl = new JLabel("Password");
        passLbl.setBounds(30, 230, 100, 25);
        panel.add(passLbl);

        JPasswordField passField = new JPasswordField();
        passField.setBounds(130, 230, 200, 25);
        panel.add(passField);

        JCheckBox robotCheck = new JCheckBox("I am not a robot.");
        robotCheck.setBounds(130, 270, 200, 25);
        robotCheck.setBackground(Color.WHITE);
        panel.add(robotCheck);

        JButton signUpBtn = new JButton("Sign Up");
        signUpBtn.setBounds(100, 310, 200, 35);
        signUpBtn.setBackground(Color.BLUE);
        signUpBtn.setForeground(Color.WHITE);
        panel.add(signUpBtn);

        JLabel signInLabel = new JLabel("Sign In");
        signInLabel.setFont(new Font("Arial", Font.BOLD, 18));
        signInLabel.setForeground(Color.BLUE);
        signInLabel.setBounds(160, 360, 100, 30);
        panel.add(signInLabel);

        JLabel email2 = new JLabel("Email");
        email2.setBounds(30, 400, 100, 25);
        panel.add(email2);

        JTextField emailLogin = new JTextField();
        emailLogin.setBounds(130, 400, 200, 25);
        panel.add(emailLogin);

        JLabel pass2 = new JLabel("Password");
        pass2.setBounds(30, 440, 100, 25);
        panel.add(pass2);

        JPasswordField passLogin = new JPasswordField();
        passLogin.setBounds(130, 440, 200, 25);
        panel.add(passLogin);

        JButton signInBtn = new JButton("Sign In");
        signInBtn.setBounds(100, 480, 200, 35);
        signInBtn.setBackground(Color.BLUE);
        signInBtn.setForeground(Color.WHITE);
        panel.add(signInBtn);

        add(panel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SignUpForm();
    }
}

