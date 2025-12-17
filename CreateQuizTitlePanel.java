package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class CreateQuizTitlePanel extends JPanel {
    public CreateQuizTitlePanel(AppContext context, ScreenNavigator navigator) {
        setLayout(new GridBagLayout());
        JTextField nameField = new JTextField(20);
        nameField.setBorder(BorderFactory.createTitledBorder("Quiz Name"));
        JButton createBtn = new JButton("Create");
        JButton backBtn = new JButton("Back");
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        gbc.gridx = 0; gbc.gridy = 0; add(nameField, gbc);
        gbc.gridy = 1; add(createBtn, gbc);
        gbc.gridy = 2; add(backBtn, gbc);
        createBtn.addActionListener(e -> {
            String title = nameField.getText().trim();
            if(!title.isEmpty()){
                Quiz newQuiz = new Quiz(title);
                context.setCurrentQuiz(newQuiz);
                context.setEditingIndex(-1); // New questions mode
                nameField.setText("");
                navigator.showScreen(MainFrame.SCREEN_EDITOR);
            }
        });
        backBtn.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_MENU));
    }
}
