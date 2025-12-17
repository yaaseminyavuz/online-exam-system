package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    public MenuPanel(AppContext context, ScreenNavigator navigator) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JButton create = new JButton("Create a Quiz");
        JButton edit = new JButton("Edit Quizzes");
        gbc.gridy=0; add(create, gbc);
        gbc.gridy=1; add(edit, gbc);
        JPanel joinP = new JPanel();
        JTextField idF = new JTextField(8);
        JButton joinB = new JButton("Join");
        joinP.add(new JLabel("ID:")); joinP.add(idF); joinP.add(joinB);
        joinP.setBorder(BorderFactory.createTitledBorder("Quick Join"));
        gbc.gridy=2; add(joinP, gbc);
        JButton logout = new JButton("Log Out");
        logout.setForeground(Color.RED);
        gbc.gridy=3; add(logout, gbc);
        create.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_CREATE_TITLE));
        edit.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_QUIZ_LIST));
        logout.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_START));
        joinB.addActionListener(e -> {
            if(context.loadQuizToPlay(idF.getText().trim())) navigator.showScreen(MainFrame.SCREEN_TAKE_QUIZ);
            else JOptionPane.showMessageDialog(this, "ID Not Found");
        });
    }
}
