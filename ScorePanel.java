package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class ScorePanel extends JPanel {
    private AppContext context;
    private JLabel scoreLabel;
    private ScreenNavigator navigator;

    public ScorePanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10,10,10,10);
        
        // Green Border for Score
        scoreLabel = new JLabel("Score: 0 / 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        scoreLabel.setPreferredSize(new Dimension(200, 50));
        scoreLabel.setHorizontalAlignment(SwingConstants.CENTER);
        
        gbc.gridx = 0; gbc.gridy = 0; add(scoreLabel, gbc);
        
        JButton seeQBtn = new JButton("See Questions"); // To Review List
        JButton menuBtn = new JButton("Back to Menu");
        
        gbc.gridy = 1; add(seeQBtn, gbc);
        gbc.gridy = 2; add(menuBtn, gbc);
        
        menuBtn.addActionListener(e -> {
            if(context.getCurrentUserEmail() != null) navigator.showScreen(MainFrame.SCREEN_MENU);
            else navigator.showScreen(MainFrame.SCREEN_START);
        });
        seeQBtn.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_REVIEW_LIST));
    }
    public void updateScore() {
        int score = context.getScore();
        int total = context.getTotalQuestions();
        scoreLabel.setText("Score: " + score + " / " + total);
    }
}
