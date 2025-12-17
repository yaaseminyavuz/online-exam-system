package OnlineExam;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class ReviewDetailPanel extends JPanel {
    private AppContext context;
    private ScreenNavigator navigator;
    private JPanel contentPanel;

    public ReviewDetailPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20,40,20,40));

        contentPanel = new JPanel(new BorderLayout(10, 20));
        add(contentPanel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton backBtn = new JButton("Back"); // To Score (Flowchart arrow)
        JButton listBtn = new JButton("See List"); // To Question List
        
        btnPanel.add(backBtn);
        btnPanel.add(listBtn);
        add(btnPanel, BorderLayout.SOUTH);

        backBtn.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_SCORE));
        listBtn.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_REVIEW_LIST));
    }

    public void refreshDetail() {
        contentPanel.removeAll();
        int idx = context.getCurrentReviewIndex();
        Question[] questions = context.getExamQuestions();
        char[] answers = context.getUserAnswers();

        if (questions != null && idx >= 0 && idx < questions.length) {
            Question q = questions[idx];
            char userAns = (idx < answers.length) ? answers[idx] : ' ';
            
            // Question Box (Green Border)
            JLabel qLabel = new JLabel("<html>" + q.getQuestion() + "</html>", SwingConstants.CENTER);
            qLabel.setFont(new Font("Arial", Font.BOLD, 16));
            qLabel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(Color.GREEN, 3),
                BorderFactory.createEmptyBorder(10,10,10,10)
            ));
            qLabel.setPreferredSize(new Dimension(500, 80));
            contentPanel.add(qLabel, BorderLayout.NORTH);

            // Options Container
            JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
            optionsPanel.add(createOptionRow(q.getA(), 'a', userAns, q.getAnswer()));
            optionsPanel.add(createOptionRow(q.getB(), 'b', userAns, q.getAnswer()));
            optionsPanel.add(createOptionRow(q.getC(), 'c', userAns, q.getAnswer()));
            optionsPanel.add(createOptionRow(q.getD(), 'd', userAns, q.getAnswer()));
            
            contentPanel.add(optionsPanel, BorderLayout.CENTER);
        }
        contentPanel.revalidate(); contentPanel.repaint();
    }

    private JPanel createOptionRow(String text, char optChar, char userAns, char correctAns) {
        JPanel p = new JPanel(new BorderLayout(10,0));
        
        // Icon
        JLabel icon = new JLabel("   ");
        icon.setFont(new Font("Arial", Font.BOLD, 24));
        icon.setPreferredSize(new Dimension(40, 40));
        
        if(optChar == correctAns) {
            icon.setText("✓");
            icon.setForeground(new Color(0, 150, 0)); // Green
        } else if(optChar == userAns) {
            icon.setText("✗");
            icon.setForeground(Color.RED);
        }

        // Option Label (Green Border)
        JLabel lbl = new JLabel(" " + text);
        lbl.setBorder(new LineBorder(Color.GREEN, 2));
        
        p.add(icon, BorderLayout.WEST);
        p.add(lbl, BorderLayout.CENTER);
        return p;
    }
}
