package OnlineExam;

import javax.swing.*;
import java.awt.*;

public class CreateQuizTitlePanel extends JPanel {

    private AppContext context;
    private ScreenNavigator navigator;

    public CreateQuizTitlePanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Create Quiz - Set Title", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel quizTitleLabel = new JLabel("Quiz Title:");
        JTextField quizTitleField = new JTextField(25);

        JButton nextButton = new JButton("Next (Write Questions)");
        JButton backButton = new JButton("Back to Menu");

        // title
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titleLabel, gbc);

        // quiz title
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        add(quizTitleLabel, gbc);

        gbc.gridx = 1;
        add(quizTitleField, gbc);

        // buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.add(nextButton);
        buttonPanel.add(backButton);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        add(buttonPanel, gbc);

        // actions
        nextButton.addActionListener(e -> {
            String title = quizTitleField.getText().trim();
            if (title.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a quiz title.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Quiz quiz = new Quiz(title);
            context.setCurrentQuiz(quiz);

            quizTitleField.setText("");

            navigator.showScreen(MainFrame.SCREEN_CREATE_QUESTIONS);
        });

        backButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_MENU));
    }
}
