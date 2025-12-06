package OnlineExam;

import javax.swing.*;
import java.awt.*;

public class QuizResultPanel extends JPanel {

    private final AppContext context;
    private final ScreenNavigator navigator;

    private JLabel quizTitleLabel;
    private JLabel summaryLabel;
    private JPanel listPanel;

    public QuizResultPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        setBackground(new Color(242, 242, 242));

        Font titleFont = new Font("Segoe UI", Font.BOLD, 22);
        Font summaryFont = new Font("Segoe UI", Font.PLAIN, 14);

        // ÜST: Quiz başlığı + özet
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        topPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        topPanel.setBackground(getBackground());

        quizTitleLabel = new JLabel("Quiz Summary", SwingConstants.CENTER);
        quizTitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        quizTitleLabel.setFont(titleFont);

        summaryLabel = new JLabel(" ", SwingConstants.CENTER);
        summaryLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        summaryLabel.setFont(summaryFont);

        topPanel.add(quizTitleLabel);
        topPanel.add(Box.createVerticalStrut(6));
        topPanel.add(summaryLabel);

        add(topPanel, BorderLayout.NORTH);

        // ORTA: Soru kartları
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(getBackground());

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(getBackground());
        add(scrollPane, BorderLayout.CENTER);

        // ALT: Main Menu butonu
        JButton mainMenuButton = new JButton("Main Menu");
        mainMenuButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        mainMenuButton.setPreferredSize(new Dimension(140, 38));
        mainMenuButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_MENU)
        );

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(getBackground());
        bottomPanel.add(mainMenuButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    // MainFrame.showScreen(SCREEN_RESULTS) içinde çağrılacak
    public void reloadResults() {
        listPanel.removeAll();

        Quiz quiz = context.getCurrentQuiz();
        int[] selected = context.getLastSelectedOptions();

        if (quiz == null || quiz.getQuestions() == null || quiz.getQuestions().isEmpty() || selected == null) {
            quizTitleLabel.setText("Quiz Summary");
            summaryLabel.setText("No data to show.");
            listPanel.revalidate();
            listPanel.repaint();
            return;
        }

        int total = quiz.getQuestions().size();
        int correctCount = 0;

        for (int i = 0; i < total; i++) {
            Question q = quiz.getQuestions().get(i);
            int userIndex = (i < selected.length) ? selected[i] : -1;
            int correctIndex = q.getCorrectOptionIndex();

            String userAns = (userIndex >= 0 && userIndex < q.getOptions().size())
                    ? q.getOptions().get(userIndex)
                    : "(no answer)";

            String correctAns = q.getOptions().get(correctIndex);

            boolean isCorrect = (userIndex == correctIndex);
            if (isCorrect) correctCount++;

            listPanel.add(createQuestionCard(i + 1, q, userIndex, correctIndex, userAns, correctAns, isCorrect));
            listPanel.add(Box.createVerticalStrut(10));
        }

        int wrongCount = total - correctCount;
        int percent = (int) Math.round((correctCount * 100.0) / total);

        quizTitleLabel.setText("Results - " + quiz.getTitle());
        summaryLabel.setText(
                "Total: " + total +
                        "   |   Correct: " + correctCount +
                        "   |   Wrong: " + wrongCount +
                        "   |   Score: " + percent + "%"
        );

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JComponent createQuestionCard(int number,
                                          Question question,
                                          int userIndex,
                                          int correctIndex,
                                          String userAnswer,
                                          String correctAnswer,
                                          boolean isCorrect) {

        Color stripColor = isCorrect ? new Color(0, 168, 0) : new Color(210, 0, 0);
        Color cardBg = Color.WHITE;

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardBg);

        // Daha kalın renkli şerit + "yuvarlak" hissi için birleşik border
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 2, 0, 2),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 10, 0, 0, stripColor),
                        BorderFactory.createCompoundBorder(
                                BorderFactory.createLineBorder(new Color(220, 220, 220), 1, true),
                                BorderFactory.createEmptyBorder(8, 12, 8, 12)
                        )
                )
        ));

        JLabel qLabel = new JLabel("<html><b>Q" + number + ":</b> " + question.getText() + "</html>");
        JLabel yourLabel = new JLabel("<html><b>Your answer:</b> " + userAnswer + "</html>");
        JLabel correctLabel = new JLabel("<html><b>Correct answer:</b> " + correctAnswer + "</html>");

        qLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        yourLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        correctLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        card.add(qLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(yourLabel);
        card.add(correctLabel);

        // Kart tıklanınca detay popup
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                showQuestionDetailDialog(number, question, userIndex, correctIndex);
            }
        });

        return card;
    }

    /**
     * Soru kartına tıklanınca açılan detay popup:
     * - Tüm şıklar listelenir
     * - Doğru şık yeşil
     * - Kullanıcının yanlış işaretlediği şık kırmızı
     * - [Your choice] ve [Correct] yazıları şık metninden SONRA gelir
     */
    private void showQuestionDetailDialog(int number, Question question, int userIndex, int correctIndex) {
        JDialog dialog = new JDialog(
                SwingUtilities.getWindowAncestor(this),
                "Question " + number,
                Dialog.ModalityType.APPLICATION_MODAL
        );
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        content.setBackground(Color.WHITE);

        JLabel qLabel = new JLabel("<html><b>Q" + number + ":</b> " + question.getText() + "</html>");
        qLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        content.add(qLabel);
        content.add(Box.createVerticalStrut(8));

        java.util.List<String> opts = question.getOptions();
        for (int i = 0; i < opts.size(); i++) {

            String letter = switch (i) {
                case 0 -> "A) ";
                case 1 -> "B) ";
                case 2 -> "C) ";
                case 3 -> "D) ";
                default -> (i + 1) + ") ";
            };

            String text = opts.get(i);

            // şıktan SONRA gelecek tag metni
            StringBuilder tagBuilder = new StringBuilder();
            if (userIndex == i && userIndex == correctIndex) {
                tagBuilder.append("  [Your choice, Correct]");
            } else {
                if (userIndex == i) {
                    tagBuilder.append("  [Your choice]");
                }
                if (i == correctIndex) {
                    if (tagBuilder.length() > 0) tagBuilder.append(", ");
                    else tagBuilder.append("  ");
                    tagBuilder.append("[Correct]");
                }
            }

            String tagText = tagBuilder.toString();

            // Renk: doğru şık yeşil, yanlış işaretlenen şık kırmızı, diğerleri siyah
            String color = null;
            if (i == correctIndex) {
                color = "green";
            }
            if (userIndex == i && userIndex != correctIndex) {
                color = "red";
            }
            if (userIndex == i && userIndex == correctIndex) {
                color = "green";
            }

            String html;
            if (color != null) {
                html = "<html><font color='" + color + "'>" + letter + text + tagText + "</font></html>";
            } else {
                html = "<html>" + letter + text + tagText + "</html>";
            }

            JLabel optionLabel = new JLabel(html);
            optionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            content.add(optionLabel);
            content.add(Box.createVerticalStrut(4));
        }

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setBackground(Color.WHITE);
        btnPanel.add(closeButton);

        content.add(Box.createVerticalStrut(10));
        content.add(btnPanel);

        dialog.setContentPane(content);
        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}
