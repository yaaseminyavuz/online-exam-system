package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    public LoginPanel(AppContext context, ScreenNavigator navigator) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5,5,5,5);
        JTextField uField = new JTextField(20);
        JPasswordField pField = new JPasswordField(20);
        gbc.gridy=0; add(new JLabel("Username:"), gbc); add(uField, gbc);
        gbc.gridy=1; add(new JLabel("Password:"), gbc); add(pField, gbc);
        JPanel btnPanel = new JPanel();
        JButton btn = new JButton("Log In"); JButton back = new JButton("Back");
        btnPanel.add(btn); btnPanel.add(back);
        gbc.gridy=2; gbc.gridwidth=2; add(btnPanel, gbc);
        btn.addActionListener(e -> {
            if(context.login(uField.getText(), new String(pField.getPassword()))) navigator.showScreen(MainFrame.SCREEN_MENU);
            else JOptionPane.showMessageDialog(this, "Invalid credentials");
        });
        back.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_START));
    }
}
