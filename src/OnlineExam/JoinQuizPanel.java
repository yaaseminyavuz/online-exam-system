package OnlineExam;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class JoinQuizPanel extends JPanel {

    private final AppContext context;
    private final ScreenNavigator navigator;
    private final JPanel listPanel;

    private final Font itemFont = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font buttonFont = new Font("Segoe UI", Font.BOLD, 13);

    public JoinQuizPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        setBackground(new Color(242, 242, 242)); // açık gri arka plan

        Font titleFont = new Font("Segoe UI", Font.BOLD, 22);

        JLabel titleLabel = new JLabel("Available Quizzes", SwingConstants.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);

        // Kartların dizileceği panel
        listPanel = new JPanel();
        listPanel.setLayout(new BoxLayout(listPanel, BoxLayout.Y_AXIS));
        listPanel.setBackground(getBackground());

        JScrollPane scrollPane = new JScrollPane(listPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(getBackground());
        add(scrollPane, BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Menu");
        backButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        backButton.setPreferredSize(new Dimension(150, 40));
        backButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_MENU)
        );

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setBackground(getBackground());
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);

        reloadQuizzes();
    }

    // MainFrame.showScreen içinde çağrılıyor
    public void reloadQuizzes() {
        listPanel.removeAll();

        if (context.getQuizzes().isEmpty()) {
            JLabel emptyLabel = new JLabel("No quizzes found. Please create a quiz first.");
            emptyLabel.setFont(itemFont);
            emptyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            listPanel.add(emptyLabel);
        } else {
            for (Quiz quiz : context.getQuizzes().values()) {
                listPanel.add(createQuizCard(quiz));
                listPanel.add(Box.createVerticalStrut(12)); // kartlar arası boşluk
            }
        }

        listPanel.revalidate();
        listPanel.repaint();
    }

    private JComponent createQuizCard(Quiz quiz) {
        // Kart görünümü
        JPanel card = new JPanel(new BorderLayout(10, 5));
        card.setBackground(Color.WHITE);
        card.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Yuvarlak hissi veren border
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 4, 0, 4),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(210, 210, 210), 1, true),
                        BorderFactory.createEmptyBorder(10, 14, 10, 14)
                )
        ));

        JLabel titleLabel = new JLabel(quiz.getTitle());
        titleLabel.setFont(itemFont);

        card.add(titleLabel, BorderLayout.CENTER);

        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");

        styleActionButton(editButton, new Color(0, 120, 215));   // mavi
        styleActionButton(deleteButton, new Color(200, 0, 0));   // kırmızı

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        card.add(buttonPanel, BorderLayout.EAST);

        // Kartın kendisine tıklayınca quiz çözme ekranına git
        MouseAdapter startListener = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                context.setCurrentQuiz(quiz);
                navigator.showScreen(MainFrame.SCREEN_TAKE_QUIZ);
            }
        };
        card.addMouseListener(startListener);
        titleLabel.addMouseListener(startListener);

        // --- SADECE OWNER İÇİN EDIT BUTONU AKTİF ---
        String owner = quiz.getOwnerEmail();              // Quiz.java'dan geliyor
        String currentUser = context.getCurrentUserEmail();

        boolean isOwner = owner != null
                && currentUser != null
                && currentUser.equals(owner);

        if (!isOwner) {
            editButton.setEnabled(false);
            editButton.setToolTipText("Only quiz owner can edit this quiz.");
        }

        // Edit action (sadece owner ise çalışır)
        editButton.addActionListener(e -> {
            if (!editButton.isEnabled()) return;
            context.setCurrentQuiz(quiz);
            navigator.showScreen(MainFrame.SCREEN_EDIT_QUIZ);
        });

        // Delete action (istersen bunu da sadece owner'a kısıtlayabiliriz)
        deleteButton.addActionListener(e -> {
            int result = JOptionPane.showConfirmDialog(
                    this,
                    "Delete quiz \"" + quiz.getTitle() + "\"?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );
            if (result == JOptionPane.YES_OPTION) {
                context.removeQuiz(quiz);
                reloadQuizzes();
            }
        });

        return card;
    }

    private void styleActionButton(JButton button, Color fg) {
        button.setFont(buttonFont);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setContentAreaFilled(false);
        button.setBorder(BorderFactory.createEmptyBorder(3, 8, 3, 8));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }
}
