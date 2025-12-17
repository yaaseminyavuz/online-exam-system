package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class CreateAccountPanel extends JPanel {
    public CreateAccountPanel(AppContext context, ScreenNavigator navigator) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);

        JTextField u = new JTextField(20);
        JTextField m = new JTextField(20);
        JPasswordField p1 = new JPasswordField(20);
        JPasswordField p2 = new JPasswordField(20);

        gbc.gridy=0; add(new JLabel("Username:"), gbc); add(u, gbc);
        gbc.gridy=1; add(new JLabel("Email:"), gbc); add(m, gbc);
        gbc.gridy=2; add(new JLabel("Password:"), gbc); add(p1, gbc);
        gbc.gridy=3; add(new JLabel("Confirm:"), gbc); add(p2, gbc);

        JPanel btnPanel = new JPanel();
        JButton btn = new JButton("Sign Up");
        JButton back = new JButton("Back");
        btnPanel.add(btn); btnPanel.add(back);
        gbc.gridy=4; gbc.gridwidth=2; add(btnPanel, gbc);

        btn.addActionListener(e -> {
            String email = m.getText();
            String pass1 = new String(p1.getPassword());
            if (!email.contains("@")) { JOptionPane.showMessageDialog(this, "Invalid Email"); return; }
            if (!pass1.equals(new String(p2.getPassword()))) { JOptionPane.showMessageDialog(this, "Mismatch Passwords"); return; }
            
            if(context.register(u.getText(), email, pass1)) {
                JOptionPane.showMessageDialog(this, "Account Created! Please Log In.");
                navigator.showScreen(MainFrame.SCREEN_LOGIN);
            } else {
                JOptionPane.showMessageDialog(this, "User exists");
            }
        });
        back.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_START));
    }
}
