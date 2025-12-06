package OnlineExam;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TakeQuizPanel extends JPanel {

    private AppContext context;
    private ScreenNavigator navigator;

    private JLabel quizTitleLabel;
    private JLabel questionLabel;
    private JPanel optionsPanel;

    private JButton prevButton;
    private JButton nextButton;
    private JButton finishButton;
    private JButton backButton;

    private List<Question> questions;
    private int currentIndex = 0;
    private int[] selectedOptions; // her soru için seçilen şık indexi (-1 = seçilmedi)

    private ButtonGroup optionsGroup;

    public TakeQuizPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        Font titleFont = new Font("Segoe UI", Font.BOLD, 20);
        Font questionFont = new Font("Segoe UI", Font.PLAIN, 16);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 13);

        // ÜST: Quiz başlığı
        quizTitleLabel = new JLabel("Quiz", SwingConstants.CENTER);
        quizTitleLabel.setFont(titleFont);
        add(quizTitleLabel, BorderLayout.NORTH);

        // ORTA: Soru + şıklar
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        questionLabel = new JLabel("Question text");
        questionLabel.setFont(questionFont);

        JPanel questionPanel = new JPanel(new BorderLayout());
        questionPanel.add(questionLabel, BorderLayout.NORTH);

        optionsPanel = new JPanel();
        optionsPanel.setLayout(new BoxLayout(optionsPanel, BoxLayout.Y_AXIS));

        questionPanel.add(optionsPanel, BorderLayout.CENTER);
        centerPanel.add(questionPanel, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // ALT: Butonlar
        prevButton = new JButton("Previous");
        nextButton = new JButton("Next");
        finishButton = new JButton("Finish");
        backButton = new JButton("Back");

        prevButton.setFont(buttonFont);
        nextButton.setFont(buttonFont);
        finishButton.setFont(buttonFont);
        backButton.setFont(buttonFont);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        bottomPanel.add(backButton);
        bottomPanel.add(prevButton);
        bottomPanel.add(nextButton);
        bottomPanel.add(finishButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Buton aksiyonları
        backButton.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_MENU));

        prevButton.addActionListener(e -> {
            saveSelectedOption();
            if (currentIndex > 0) {
                currentIndex--;
                showQuestion();
            }
        });

        nextButton.addActionListener(e -> {
            saveSelectedOption();
            if (currentIndex < questions.size() - 1) {
                currentIndex++;
                showQuestion();
            }
        });

        finishButton.addActionListener(e -> {
            saveSelectedOption();                          // son sorudaki seçimi kaydet
            context.setLastSelectedOptions(selectedOptions); // AppContext'e koy
            navigator.showScreen(MainFrame.SCREEN_RESULTS);  // sonuç ekranına geç
        });


        // ilk yükleme
        reloadQuiz();
    }

    // MainFrame.showScreen içinde çağıracağız
    public void reloadQuiz() {
        Quiz quiz = context.getCurrentQuiz();

        if (quiz == null) {
            quizTitleLabel.setText("No quiz selected");
            questions = java.util.Collections.emptyList();
            disableAll();
            questionLabel.setText("No quiz selected.");
            optionsPanel.removeAll();
            optionsPanel.revalidate();
            optionsPanel.repaint();
            return;
        }

        quizTitleLabel.setText(quiz.getTitle());
        questions = quiz.getQuestions();

        if (questions == null || questions.isEmpty()) {
            questions = java.util.Collections.emptyList();
            disableAll();
            questionLabel.setText("This quiz has no questions.");
            optionsPanel.removeAll();
            optionsPanel.revalidate();
            optionsPanel.repaint();
            return;
        }

        selectedOptions = new int[questions.size()];
        for (int i = 0; i < selectedOptions.length; i++) {
            selectedOptions[i] = -1;
        }
        currentIndex = 0;

        enableAll();
        showQuestion();
    }

    private void showQuestion() {
        if (questions.isEmpty()) return;

        Question q = questions.get(currentIndex);
        questionLabel.setText((currentIndex + 1) + ". " + q.getText());

        optionsPanel.removeAll();
        optionsGroup = new ButtonGroup();

        java.util.List<String> opts = q.getOptions();
        for (int i = 0; i < opts.size(); i++) {
            JRadioButton rb = new JRadioButton(opts.get(i));
            rb.setActionCommand(String.valueOf(i));
            optionsGroup.add(rb);
            optionsPanel.add(rb);

            if (selectedOptions[currentIndex] == i) {
                rb.setSelected(true);
            }
        }

        optionsPanel.revalidate();
        optionsPanel.repaint();

        prevButton.setEnabled(currentIndex > 0);
        nextButton.setEnabled(currentIndex < questions.size() - 1);
    }

    private void saveSelectedOption() {
        if (optionsGroup == null) return;
        ButtonModel selected = optionsGroup.getSelection();
        if (selected != null) {
            int idx = Integer.parseInt(selected.getActionCommand());
            selectedOptions[currentIndex] = idx;
        }
    }

    private int calculateScore() {
        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            int selected = selectedOptions[i];
            if (selected == q.getCorrectOptionIndex()) {
                score++;
            }
        }
        return score;
    }

    private void disableAll() {
        prevButton.setEnabled(false);
        nextButton.setEnabled(false);
        finishButton.setEnabled(false);
    }

    private void enableAll() {
        prevButton.setEnabled(true);
        nextButton.setEnabled(true);
        finishButton.setEnabled(true);
    }
}
