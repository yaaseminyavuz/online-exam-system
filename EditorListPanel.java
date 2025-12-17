package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class EditorListPanel extends JPanel {
    private AppContext context;
    private ScreenNavigator navigator;
    private JPanel listContainer;

    public EditorListPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;
        
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("Questions List (Select to Edit)");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        listContainer = new JPanel();
        listContainer.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JScrollPane scroll = new JScrollPane(listContainer);
        add(scroll, BorderLayout.CENTER);
        
        // This screen technically loops back to Editor via the buttons
    }

    public void refreshList() {
        listContainer.removeAll();
        Quiz q = context.getCurrentQuiz();
        
        if (q != null && q.getQuestions() != null) {
            int size = q.getQuestions().getSize();
            for (int i = 0; i < size; i++) {
                JButton qBtn = new JButton("Question " + (i + 1));
                qBtn.setBackground(Color.RED);
                qBtn.setForeground(Color.WHITE);
                qBtn.setPreferredSize(new Dimension(150, 40));
                
                final int idx = i;
                qBtn.addActionListener(e -> {
                    context.setEditingIndex(idx);
                    navigator.showScreen(MainFrame.SCREEN_EDITOR);
                });
                listContainer.add(qBtn);
            }
        }
        listContainer.revalidate(); listContainer.repaint();
    }
}
