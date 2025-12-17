package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class StartPanel extends JPanel {
    public StartPanel(AppContext context, ScreenNavigator navigator) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        JButton signUp = new JButton("Sign Up");
        JButton logIn = new JButton("Log In");
        JButton join = new JButton("Join");
        Dimension d = new Dimension(200,40);
        signUp.setPreferredSize(d); logIn.setPreferredSize(d); join.setPreferredSize(d);
        gbc.gridy=0; add(signUp, gbc);
        gbc.gridy=1; add(logIn, gbc);
        gbc.gridy=2; add(join, gbc);
        signUp.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_REGISTER));
        logIn.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_LOGIN));
        join.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_JOIN_BY_ID));
    }
}
