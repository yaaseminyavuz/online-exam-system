package OnlineExam;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class EditQuizPanel extends JPanel {

    private final AppContext context;
    private final ScreenNavigator navigator;

    private JLabel quizTitleLabel;
    private JLabel questionIndexLabel;
    private JTextArea questionTextArea;

    private JTextField optionAField;
    private JTextField optionBField;
    private JTextField optionCField;
    private JTextField optionDField;

    private JRadioButton optionARadio;
    private JRadioButton optionBRadio;
    private JRadioButton optionCRadio;
    private JRadioButton optionDRadio;

    private JButton prevButton;
    private JButton nextButton;
    private JButton saveButton;
    private JButton backButton;

    private Quiz quiz;
    private List<Question> questions;
    private int currentIndex = 0;

    public EditQuizPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        setLayout(new BorderLayout(10, 10));

        Font titleFont = new Font("Segoe UI", Font.BOLD, 18);
        Font labelFont = new Font("Segoe UI", Font.PLAIN, 14);
        Font buttonFont = new Font("Segoe UI", Font.PLAIN, 14);

        // ---------- TOP ----------
        quizTitleLabel = new JLabel("Edit Quiz", SwingConstants.CENTER);
        quizTitleLabel.setFont(titleFont);

        questionIndexLabel = new JLabel("Question 1 / 1", SwingConstants.CENTER);
        questionIndexLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.add(quizTitleLabel);
        topPanel.add(Box.createVerticalStrut(4));
        topPanel.add(questionIndexLabel);

        add(topPanel, BorderLayout.NORTH);

        // ---------- CENTER ----------
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        // Question area
        JPanel questionPanel = new JPanel(new BorderLayout(5, 5));
        JLabel questionLabel = new JLabel("Question Text:");
        questionLabel.setFont(labelFont);

        questionTextArea = new JTextArea(4, 40);
        questionTextArea.setLineWrap(true);
        questionTextArea.setWrapStyleWord(true);
        questionTextArea.setFont(labelFont);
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

        optionAField.setFont(labelFont);
        optionBField.setFont(labelFont);
        optionCField.setFont(labelFont);
        optionDField.setFont(labelFont);

        // Row A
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
                "<html><i>Edit the question and options. " +
                        "Correct option info is only for you; students won't see it.</i></html>");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));

        JPanel optionsContainer = new JPanel(new BorderLayout());
        optionsContainer.add(optionsPanel, BorderLayout.CENTER);
        optionsContainer.add(infoLabel, BorderLayout.SOUTH);

        centerPanel.add(optionsContainer, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // ---------- BOTTOM ----------
        prevButton = new JButton("Previous Question");
        nextButton = new JButton("Next Question");
        saveButton = new JButton("Save Changes");
        backButton = new JButton("Back to Menu");

        prevButton.setFont(buttonFont);
        nextButton.setFont(buttonFont);
        saveButton.setFont(buttonFont);
        backButton.setFont(buttonFont);

        Dimension navSize = new Dimension(160, 38);
        prevButton.setPreferredSize(navSize);
        nextButton.setPreferredSize(navSize);
        saveButton.setPreferredSize(new Dimension(150, 38));
        backButton.setPreferredSize(new Dimension(150, 38));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        bottomPanel.add(backButton);
        bottomPanel.add(prevButton);
        bottomPanel.add(nextButton);
        bottomPanel.add(saveButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Actions
        backButton.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_MENU));

        prevButton.addActionListener(e -> {
            if (!saveCurrentQuestion()) return;
            if (currentIndex > 0) {
                currentIndex--;
                loadQuestion();
            }
        });

        nextButton.addActionListener(e -> {
            if (!saveCurrentQuestion()) return;
            if (currentIndex < questions.size() - 1) {
                currentIndex++;
                loadQuestion();
            }
        });

        saveButton.addActionListener(e -> {
            if (saveCurrentQuestion()) {
                JOptionPane.showMessageDialog(this,
                        "Changes saved for question " + (currentIndex + 1) + ".",
                        "Saved",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    public void reloadQuiz() {
        quiz = context.getCurrentQuiz();
        if (quiz == null) {
            JOptionPane.showMessageDialog(this,
                    "No quiz selected to edit.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            navigator.showScreen(MainFrame.SCREEN_MENU);
            return;
        }

        questions = quiz.getQuestions();
        if (questions == null || questions.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "This quiz has no questions to edit.",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
            navigator.showScreen(MainFrame.SCREEN_MENU);
            return;
        }

        quizTitleLabel.setText("Edit Quiz: " + quiz.getTitle());
        currentIndex = 0;
        loadQuestion();
    }

    private void loadQuestion() {
        if (questions == null || questions.isEmpty()) return;
        Question q = questions.get(currentIndex);

        questionTextArea.setText(q.getText());

        List<String> opts = q.getOptions();
        String a = opts.size() > 0 ? opts.get(0) : "";
        String b = opts.size() > 1 ? opts.get(1) : "";
        String c = opts.size() > 2 ? opts.get(2) : "";
        String d = opts.size() > 3 ? opts.get(3) : "";

        optionAField.setText(a);
        optionBField.setText(b);
        optionCField.setText(c);
        optionDField.setText(d);

        optionARadio.setSelected(false);
        optionBRadio.setSelected(false);
        optionCRadio.setSelected(false);
        optionDRadio.setSelected(false);

        int correct = q.getCorrectOptionIndex();
        if (correct == 0) optionARadio.setSelected(true);
        else if (correct == 1) optionBRadio.setSelected(true);
        else if (correct == 2) optionCRadio.setSelected(true);
        else if (correct == 3) optionDRadio.setSelected(true);

        int total = questions.size();
        questionIndexLabel.setText("Question " + (currentIndex + 1) + " / " + total);

        prevButton.setEnabled(currentIndex > 0);
        nextButton.setEnabled(currentIndex < total - 1);
    }

    private boolean saveCurrentQuestion() {
        if (questions == null || questions.isEmpty()) return true;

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
            return false;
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
            return false;
        }

        List<String> newOpts = new ArrayList<>();
        newOpts.add(a);
        newOpts.add(b);
        newOpts.add(c);
        newOpts.add(d);

        Question q = questions.get(currentIndex);
        q.setText(questionText);
        q.setOptions(newOpts);
        q.setCorrectOptionIndex(correctIndex);

        context.saveToFile();

        return true;
    }
}
