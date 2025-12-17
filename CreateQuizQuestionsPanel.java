package OnlineExam;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class CreateQuizQuestionsPanel extends JPanel {
    private AppContext context;
    private ScreenNavigator navigator;
    
    private JTextField qText;
    private JTextField tfA, tfB, tfC, tfD, tfTime;
    private JRadioButton rbA, rbB, rbC, rbD;
    private ButtonGroup grp;
    
    public CreateQuizQuestionsPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;
        
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel title = new JLabel("Editor Page");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(10, 20));
        
        // Question Box (Gray Border)
        qText = new JTextField();
        qText.setFont(new Font("Arial", Font.PLAIN, 16));
        qText.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.GRAY, 3),
            BorderFactory.createEmptyBorder(10,10,10,10)
        ));
        center.add(qText, BorderLayout.NORTH);

        // Options
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 10, 10));
        grp = new ButtonGroup();
        rbA = new JRadioButton(); grp.add(rbA);
        rbB = new JRadioButton(); grp.add(rbB);
        rbC = new JRadioButton(); grp.add(rbC);
        rbD = new JRadioButton(); grp.add(rbD);
        
        tfA = new JTextField(); tfB = new JTextField();
        tfC = new JTextField(); tfD = new JTextField();
        tfTime = new JTextField(4);

        optionsPanel.add(createRow(rbA, tfA));
        optionsPanel.add(createRow(rbB, tfB));
        optionsPanel.add(createRow(rbC, tfC));
        optionsPanel.add(createRow(rbD, tfD));
        
        center.add(optionsPanel, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        // Buttons (Matching Diagram)
        JPanel btnPanel = new JPanel();
        JButton nextBtn = new JButton("Next Question");
        JButton listBtn = new JButton("See List");
        JButton saveBtn = new JButton("Save"); // "Save" -> Main Menu
        
        // Extra: Time input (Cherry on top)
        JPanel timeP = new JPanel(); timeP.add(new JLabel("Time:")); timeP.add(tfTime);
        timeP.setBorder(new LineBorder(Color.BLACK));
        
        btnPanel.add(timeP);
        btnPanel.add(nextBtn);
        btnPanel.add(listBtn);
        btnPanel.add(saveBtn);
        
        add(btnPanel, BorderLayout.SOUTH);

        // --- Actions ---
        
        // NEXT: Adds/Updates current and Clears for next
        nextBtn.addActionListener(e -> {
            saveCurrentState();
            context.setEditingIndex(-1); // Switch to "Add New" mode
            loadCurrentState(); // Reloads (clears fields)
        });

        // SEE LIST: Adds/Updates current and goes to list
        listBtn.addActionListener(e -> {
            saveCurrentState();
            navigator.showScreen(MainFrame.SCREEN_EDITOR_LIST);
        });

        // SAVE: Adds/Updates current, Saves File, Goes to Menu
        saveBtn.addActionListener(e -> {
            saveCurrentState();
            String id = context.saveCurrentQuiz();
            JOptionPane.showMessageDialog(this, "Quiz Saved! ID: " + id);
            navigator.showScreen(MainFrame.SCREEN_MENU);
        });
    }

    private JPanel createRow(JRadioButton rb, JTextField tf){
        JPanel p = new JPanel(new BorderLayout(10, 0));
        rb.setForeground(Color.BLUE); // VISUAL: Blue Text/Dot
        tf.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(Color.GRAY, 3), // VISUAL: Gray Border
            BorderFactory.createEmptyBorder(5,5,5,5)
        ));
        p.add(rb, BorderLayout.WEST);
        p.add(tf, BorderLayout.CENTER);
        return p;
    }

    public void loadCurrentState() {
        int idx = context.getEditingIndex();
        Quiz quiz = context.getCurrentQuiz();
        if(quiz == null) return;
        
        if (idx >= 0) {
            // Edit Existing
            Question q = quiz.getQuestions().getQuestionAt(idx);
            if(q != null) {
                qText.setText(q.getQuestion());
                tfA.setText(q.getA()); tfB.setText(q.getB());
                tfC.setText(q.getC()); tfD.setText(q.getD());
                tfTime.setText(String.valueOf(q.getTime()));
                grp.clearSelection();
                if(q.getAnswer()=='a') rbA.setSelected(true);
                if(q.getAnswer()=='b') rbB.setSelected(true);
                if(q.getAnswer()=='c') rbC.setSelected(true);
                if(q.getAnswer()=='d') rbD.setSelected(true);
            }
        } else {
            // New Question
            qText.setText("");
            tfA.setText(""); tfB.setText(""); tfC.setText(""); tfD.setText("");
            tfTime.setText("30");
            grp.clearSelection();
        }
    }

    private void saveCurrentState() {
        if(!validateFields()) return;
        
        int idx = context.getEditingIndex();
        Quiz quiz = context.getCurrentQuiz();
        
        char ans = ' ';
        if(rbA.isSelected()) ans='a'; if(rbB.isSelected()) ans='b';
        if(rbC.isSelected()) ans='c'; if(rbD.isSelected()) ans='d';
        
        int time = 30;
        try { time = Integer.parseInt(tfTime.getText()); } catch(Exception e){}

        if (idx >= 0) {
            // Update Existing (Using getQuestionAt since it returns reference)
            Question q = quiz.getQuestions().getQuestionAt(idx);
            if(q != null) {
                q.setQuestion(qText.getText());
                q.setA(tfA.getText()); q.setB(tfB.getText());
                q.setC(tfC.getText()); q.setD(tfD.getText());
                q.setAnswer(ans); q.setTime(time);
            }
        } else {
            // Insert New
            Question q = new Question(qText.getText(), tfA.getText(), tfB.getText(), tfC.getText(), tfD.getText(), ans, time);
            quiz.addQuestion(q);
            // After insert, we are technically editing the last one, 
            // but usually "Next" clears this anyway.
        }
    }
    
    private boolean validateFields() {
        return !qText.getText().isEmpty() && !tfA.getText().isEmpty() && grp.getSelection() != null;
    }
}
