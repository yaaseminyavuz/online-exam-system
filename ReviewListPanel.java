package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class ReviewListPanel extends JPanel {
    private AppContext context;
    private ScreenNavigator navigator;
    private JPanel listContainer;

    public ReviewListPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;
        
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("Review Questions");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        listContainer = new JPanel();
        listContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10)); // Grid of buttons
        JScrollPane scroll = new JScrollPane(listContainer);
        add(scroll, BorderLayout.CENTER);

        JButton backBtn = new JButton("Back to Score");
        backBtn.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_SCORE));
        add(backBtn, BorderLayout.SOUTH);
    }

    public void refreshList() {
        listContainer.removeAll();
        Question[] questions = context.getExamQuestions();
        
        if (questions != null) {
            for (int i = 0; i < questions.length; i++) {
                JButton qBtn = new JButton("Question " + (i + 1));
                qBtn.setBackground(Color.RED); // From Flowchart
                qBtn.setForeground(Color.WHITE);
                qBtn.setPreferredSize(new Dimension(150, 40));
                
                final int idx = i;
                qBtn.addActionListener(e -> {
                    context.setCurrentReviewIndex(idx);
                    navigator.showScreen(MainFrame.SCREEN_REVIEW_DETAIL);
                });
                listContainer.add(qBtn);
            }
        }
        listContainer.revalidate(); listContainer.repaint();
    }
}
