package OnlineExam;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class QuizListPanel extends JPanel {
    private AppContext context;
    private ScreenNavigator navigator;
    private JPanel listContainer;

    public QuizListPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JLabel title = new JLabel("Your Quizzes (Edit/Delete)");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title, BorderLayout.NORTH);

        listContainer = new JPanel();
        listContainer.setLayout(new BoxLayout(listContainer, BoxLayout.Y_AXIS));
        JScrollPane scroll = new JScrollPane(listContainer);
        add(scroll, BorderLayout.CENTER);

        JButton backBtn = new JButton("Back to Menu");
        backBtn.addActionListener(e -> navigator.showScreen(MainFrame.SCREEN_MENU));
        add(backBtn, BorderLayout.SOUTH);
    }

    public void refreshList() {
        listContainer.removeAll();
        File folder = new File("quizdata");
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".txt"));
        String currentUser = context.getCurrentUserEmail();

        if (files != null) {
            for (File f : files) {
                if (isAuthor(f, currentUser)) addQuizRow(f);
            }
        }
        listContainer.revalidate(); listContainer.repaint();
    }
    
    private void addQuizRow(File f) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        String id = f.getName().replace(".txt", "");
        JLabel lbl = new JLabel("ID: " + id);
        lbl.setPreferredSize(new Dimension(100, 30));
        JButton editBtn = new JButton("Edit");
        JButton delBtn = new JButton("Delete");
        delBtn.setForeground(Color.RED);
        
        editBtn.addActionListener(e -> {
            if(context.loadQuizToEdit(id)) navigator.showScreen(MainFrame.SCREEN_EDITOR_LIST);
        });
        delBtn.addActionListener(e -> {
            if(JOptionPane.showConfirmDialog(this, "Delete?") == JOptionPane.YES_OPTION) { f.delete(); refreshList(); }
        });
        row.add(lbl); row.add(editBtn); row.add(delBtn);
        listContainer.add(row);
    }

    private boolean isAuthor(File f, String user) {
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(f))) {
            String line;
            while((line = br.readLine()) != null) if (line.startsWith("Author:")) return context.extractValue(line).equals(user);
        } catch(Exception e) {}
        return false;
    }
}
