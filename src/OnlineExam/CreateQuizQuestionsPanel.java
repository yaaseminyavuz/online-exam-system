package OnlineExam;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CreateQuizQuestionsPanel extends JPanel {

    private AppContext context;
    private ScreenNavigator navigator;

    private JLabel quizTitleLabel;
    private JLabel questionNumberLabel;
    private JTextArea questionTextArea;

    private JTextField optionAField;
    private JTextField optionBField;
    private JTextField optionCField;
    private JTextField optionDField;

    private JRadioButton optionARadio;
    private JRadioButton optionBRadio;
    private JRadioButton optionCRadio;
    private JRadioButton optionDRadio;

    private int questionNumber = 1;

    public CreateQuizQuestionsPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        setLayout(new BorderLayout(10, 10));

        // ---------- TOP ----------
        quizTitleLabel = new JLabel("Quiz: ", SwingConstants.CENTER);
        quizTitleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));

        questionNumberLabel = new JLabel("Question 1");
        questionNumberLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(quizTitleLabel, BorderLayout.NORTH);
        topPanel.add(questionNumberLabel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);

        // ---------- CENTER ----------
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        // Question area
        JPanel questionPanel = new JPanel(new BorderLayout(5, 5));
        JLabel questionLabel = new JLabel("Question Text:");
        questionTextArea = new JTextArea(4, 40);
        questionTextArea.setLineWrap(true);
        questionTextArea.setWrapStyleWord(true);
        JScrollPane questionScroll = new JScrollPane(questionTextArea);

        questionPanel.add(questionLabel, BorderLayout.NORTH);
        questionPanel.add(questionScroll, BorderLayout.CENTER);

        centerPanel.add(questionPanel, BorderLayout.NORTH);

        // Options panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setBorder(BorderFactory.createTitledBorder("Options (Choices)"));
        optionsPanel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(2, 4, 2, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        optionAField = new JTextField(30);
        optionBField = new JTextField(30);
        optionCField = new JTextField(30);
        optionDField = new JTextField(30);

        optionARadio = new JRadioButton();
        optionBRadio = new JRadioButton();
        optionCRadio = new JRadioButton();
        optionDRadio = new JRadioButton();

        ButtonGroup group = new ButtonGroup();
        group.add(optionARadio);
        group.add(optionBRadio);
        group.add(optionCRadio);
        group.add(optionDRadio);

        Font labelFont = new Font("Segoe UI", Font.PLAIN, 13);
        optionAField.setFont(labelFont);
        optionBField.setFont(labelFont);
        optionCField.setFont(labelFont);
        optionDField.setFont(labelFont);

        // Row A:  radio  A)  [field]
        gbc.gridy = 0;

        gbc.gridx = 0;
        gbc.weightx = 0;
        optionsPanel.add(optionARadio, gbc);

        gbc.gridx = 1;
        optionsPanel.add(new JLabel("A)"), gbc);

        gbc.gridx = 2;
        gbc.weightx = 1.0;
        optionsPanel.add(optionAField, gbc);

        // Row B
        gbc.gridy = 1;

        gbc.gridx = 0;
        gbc.weightx = 0;
        optionsPanel.add(optionBRadio, gbc);

        gbc.gridx = 1;
        optionsPanel.add(new JLabel("B)"), gbc);

        gbc.gridx = 2;
        gbc.weightx = 1.0;
        optionsPanel.add(optionBField, gbc);

        // Row C
        gbc.gridy = 2;

        gbc.gridx = 0;
        gbc.weightx = 0;
        optionsPanel.add(optionCRadio, gbc);

        gbc.gridx = 1;
        optionsPanel.add(new JLabel("C)"), gbc);

        gbc.gridx = 2;
        gbc.weightx = 1.0;
        optionsPanel.add(optionCField, gbc);

        // Row D
        gbc.gridy = 3;

        gbc.gridx = 0;
        gbc.weightx = 0;
        optionsPanel.add(optionDRadio, gbc);

        gbc.gridx = 1;
        optionsPanel.add(new JLabel("D)"), gbc);

        gbc.gridx = 2;
        gbc.weightx = 1.0;
        optionsPanel.add(optionDField, gbc);

        JLabel infoLabel = new JLabel(
                "<html><i>Correct option information is only for you. " +
                        "Students will NOT see which one is correct while solving.</i></html>");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));

        JPanel optionsContainer = new JPanel(new BorderLayout());
        optionsContainer.add(optionsPanel, BorderLayout.CENTER);
        optionsContainer.add(infoLabel, BorderLayout.SOUTH);

        centerPanel.add(optionsContainer, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // ---------- BOTTOM ----------
        JButton saveNextButton = new JButton("Save & Next Question");
        JButton finishButton = new JButton("Finish Quiz");
        JButton cancelButton = new JButton("Cancel (Back to Menu)");

        saveNextButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        finishButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cancelButton.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        bottomPanel.add(saveNextButton);
        bottomPanel.add(finishButton);
        bottomPanel.add(cancelButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // actions
        saveNextButton.addActionListener(e -> saveQuestion(false));
        finishButton.addActionListener(e -> saveQuestion(true));
        cancelButton.addActionListener(e -> {
            context.setCurrentQuiz(null);
            navigator.showScreen(MainFrame.SCREEN_MENU);
        });
    }

    private void saveQuestion(boolean finishAfter) {
        Quiz quiz = context.getCurrentQuiz();
        if (quiz == null) {
            JOptionPane.showMessageDialog(this,
                    "No active quiz. Please set quiz title first.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        String questionText = questionTextArea.getText().trim();
        String a = optionAField.getText().trim();
        String b = optionBField.getText().trim();
        String c = optionCField.getText().trim();
        String d = optionDField.getText().trim();

        if (questionText.isEmpty() || a.isEmpty() || b.isEmpty() || c.isEmpty() || d.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in the question and all four options.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        int correctIndex = -1;
        if (optionARadio.isSelected()) correctIndex = 0;
        else if (optionBRadio.isSelected()) correctIndex = 1;
        else if (optionCRadio.isSelected()) correctIndex = 2;
        else if (optionDRadio.isSelected()) correctIndex = 3;

        if (correctIndex == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select which option is correct.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<String> options = new ArrayList<>();
        options.add(a);
        options.add(b);
        options.add(c);
        options.add(d);

        quiz.addQuestion(new Question(questionText, options, correctIndex));

        if (finishAfter) {
            context.addQuiz(quiz); // içinde saveToFile çağırıyorsan ekstra gerek yok

            JOptionPane.showMessageDialog(this,
                    "Quiz \"" + quiz.getTitle() + "\" saved with "
                            + quiz.getQuestions().size() + " questions.",
                    "Quiz Saved",
                    JOptionPane.INFORMATION_MESSAGE);

            context.setCurrentQuiz(null);
            navigator.showScreen(MainFrame.SCREEN_MENU);
            resetFields();
        } else {
            questionNumber++;
            questionNumberLabel.setText("Question " + questionNumber);
            questionTextArea.setText("");
            optionAField.setText("");
            optionBField.setText("");
            optionCField.setText("");
            optionDField.setText("");
            optionARadio.setSelected(false);
            optionBRadio.setSelected(false);
            optionCRadio.setSelected(false);
            optionDRadio.setSelected(false);
        }
    }

    private void resetFields() {
        questionNumber = 1;
        questionNumberLabel.setText("Question 1");
        questionTextArea.setText("");
        optionAField.setText("");
        optionBField.setText("");
        optionCField.setText("");
        optionDField.setText("");
        optionARadio.setSelected(false);
        optionBRadio.setSelected(false);
        optionCRadio.setSelected(false);
        optionDRadio.setSelected(false);
    }

    @Override
    public void setVisible(boolean aFlag) {
        super.setVisible(aFlag);
        if (aFlag) {
            Quiz quiz = context.getCurrentQuiz();
            if (quiz != null) {
                quizTitleLabel.setText("Quiz: " + quiz.getTitle());
            } else {
                quizTitleLabel.setText("Quiz: ");
            }
            resetFields();
        }
    }
}
