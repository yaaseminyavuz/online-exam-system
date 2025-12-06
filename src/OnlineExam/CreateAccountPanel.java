package OnlineExam;

import javax.swing.*;
import java.awt.*;

public class CreateAccountPanel extends JPanel {

    private final AppContext context;
    private final ScreenNavigator navigator;

    public CreateAccountPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        Font titleFont = new Font("Segoe UI", Font.BOLD, 20);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 14);

        JLabel titleLabel = new JLabel("Create Account", SwingConstants.CENTER);
        titleLabel.setFont(titleFont);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(labelFont);
        JTextField emailField = new JTextField(20);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(labelFont);
        JPasswordField passwordField = new JPasswordField(20);

        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(labelFont);
        JPasswordField confirmField = new JPasswordField(20);

        JButton createButton = new JButton("Create Account");
        JButton backButton = new JButton("Back to Login");
        createButton.setFont(buttonFont);
        backButton.setFont(buttonFont);

        // --- Yerleşim ---

        // Başlık
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        // Email
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        add(emailLabel, gbc);
        gbc.gridx = 1;
        add(emailField, gbc);

        // Password
        gbc.gridy = 2;
        gbc.gridx = 0;
        add(passwordLabel, gbc);
        gbc.gridx = 1;
        add(passwordField, gbc);

        // Confirm Password
        gbc.gridy = 3;
        gbc.gridx = 0;
        add(confirmLabel, gbc);
        gbc.gridx = 1;
        add(confirmField, gbc);

        // Butonlar
        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        buttonPanel.add(createButton);
        buttonPanel.add(backButton);
        add(buttonPanel, gbc);

        // --- Aksiyonlar ---

        createButton.addActionListener(e -> {
            String email = emailField.getText().trim();
            String pass = new String(passwordField.getPassword());
            String confirm = new String(confirmField.getPassword());

            if (email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all fields.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!pass.equals(confirm)) {
                JOptionPane.showMessageDialog(this,
                        "Passwords do not match.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // AppContext içindeki helper ile kullanıcı ekle
            boolean ok = context.addUser(email, pass);
            if (!ok) {
                JOptionPane.showMessageDialog(this,
                        "This email is already registered or invalid.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Başarılı ise otomatik login + remember last user
            context.setCurrentUserEmail(email);
            context.setLastLoggedInEmail(email);

            JOptionPane.showMessageDialog(this,
                    "Account created. You are now logged in as " + email,
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);

            navigator.showScreen(MainFrame.SCREEN_MENU);
        });

        backButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_LOGIN)
        );
    }
}
