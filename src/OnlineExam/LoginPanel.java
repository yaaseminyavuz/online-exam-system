package OnlineExam;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class LoginPanel extends JPanel {

    private AppContext context;
    private ScreenNavigator navigator;

    public LoginPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Online Exam System - Login", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

        JLabel emailLabel = new JLabel("Email:");
        JTextField emailField = new JTextField(20);

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField(20);

        JButton loginButton = new JButton("Log In");
        JButton registerButton = new JButton("Create Account");

        // NEW BUTTON ↓
        JButton continueButton = new JButton("Continue Without Login");
        continueButton.setPreferredSize(new Dimension(180, 28));


        // title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        // email
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        add(emailLabel, gbc);

        gbc.gridx = 1;
        add(emailField, gbc);

        // password
        gbc.gridy = 2;
        gbc.gridx = 0;
        add(passwordLabel, gbc);

        gbc.gridx = 1;
        add(passwordField, gbc);

        // buttons panel
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);
        add(buttonPanel, gbc);

        // NEW BUTTON PLACEMENT ↓
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(continueButton, gbc);

        // LOGIN action
        loginButton.addActionListener(e -> {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (email.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter email and password.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Map<String, String> users = context.getUsers();
            if (users.containsKey(email) && users.get(email).equals(password)) {
                context.setCurrentUserEmail(email);
                context.setLastLoggedInEmail(email);
                navigator.showScreen(MainFrame.SCREEN_MENU);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Invalid email or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // CREATE ACCOUNT action
        registerButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_REGISTER)
        );

        // NEW ACTION — NO LOGIN REQUIRED ↓
        continueButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_MENU)
        );
    }
}
