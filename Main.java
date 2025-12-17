package OnlineExam;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) { }

        SwingUtilities.invokeLater(() -> {
            AppContext context = new AppContext();
            MainFrame mainFrame = new MainFrame(context);
            mainFrame.setVisible(true);
        });
    }
}
