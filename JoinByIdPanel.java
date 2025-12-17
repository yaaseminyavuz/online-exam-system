package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class JoinByIdPanel extends JPanel {
    public JoinByIdPanel(AppContext context, ScreenNavigator navigator) {
        setLayout(new FlowLayout(FlowLayout.CENTER, 20, 100));
        JTextField idField = new JTextField(15);
        idField.setBorder(BorderFactory.createTitledBorder("Enter Quiz ID"));
        JButton joinBtn = new JButton("Join");
        JButton backBtn = new JButton("Back");
        add(idField); add(joinBtn); add(backBtn);
        joinBtn.addActionListener(e -> {
            if(context.loadQuizToPlay(idField.getText().trim())) navigator.showScreen(MainFrame.SCREEN_TAKE_QUIZ);
            else JOptionPane.showMessageDialog(this, "ID not found!");
        });
        backBtn.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_START));
    }
}
