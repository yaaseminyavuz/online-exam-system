package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class TakeQuizPanel extends JPanel {
    private AppContext context;
    private ScreenNavigator navigator;
    private JLabel qLabel, timerLabel;
    private JRadioButton rbA, rbB, rbC, rbD;
    private ButtonGroup grp;
    private Timer timer;
    private int timeLeft;

    public TakeQuizPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel top = new JPanel(new BorderLayout());
        timerLabel = new JLabel("Time: --");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timerLabel.setForeground(Color.RED);
        top.add(timerLabel, BorderLayout.EAST);
        
        qLabel = new JLabel("Question...");
        qLabel.setBorder(BorderFactory.createLineBorder(Color.GREEN, 2));
        qLabel.setPreferredSize(new Dimension(400, 60));
        qLabel.setHorizontalAlignment(SwingConstants.CENTER);
        top.add(qLabel, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1));
        grp = new ButtonGroup();
        rbA = new JRadioButton(); grp.add(rbA); optionsPanel.add(rbA);
        rbB = new JRadioButton(); grp.add(rbB); optionsPanel.add(rbB);
        rbC = new JRadioButton(); grp.add(rbC); optionsPanel.add(rbC);
        rbD = new JRadioButton(); grp.add(rbD); optionsPanel.add(rbD);
        add(optionsPanel, BorderLayout.CENTER);

        JButton nextBtn = new JButton("Next / Finish");
        add(nextBtn, BorderLayout.SOUTH);

        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time: " + timeLeft);
            if(timeLeft <= 0) submitAndNext();
        });
        nextBtn.addActionListener(e -> submitAndNext());
    }

    private void submitAndNext() {
        timer.stop();
        char ans = ' ';
        if(rbA.isSelected()) ans='a'; if(rbB.isSelected()) ans='b'; if(rbC.isSelected()) ans='c'; if(rbD.isSelected()) ans='d';
        context.submitAnswer(ans);
        if(context.isExamFinished()) navigator.showScreen(MainFrame.SCREEN_SCORE);
        else loadNextQuestion();
    }

    public void startQuiz() { loadNextQuestion(); }
    private void loadNextQuestion() {
        grp.clearSelection();
        Question q = context.getCurrentExamQuestion();
        if(q != null) {
            qLabel.setText("<html>" + q.getQuestion() + "</html>");
            rbA.setText(q.getA()); rbB.setText(q.getB()); rbC.setText(q.getC()); rbD.setText(q.getD());
            timeLeft = q.getTime(); 
            timerLabel.setText("Time: " + timeLeft);
            timer.restart();
        }
    }
}
