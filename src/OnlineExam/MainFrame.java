package OnlineExam;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements ScreenNavigator {

    public static final String SCREEN_LOGIN            = "login";
    public static final String SCREEN_MENU             = "menu";
    public static final String SCREEN_CREATE_QUESTIONS = "createQuestions";
    public static final String SCREEN_JOIN_QUIZ        = "joinQuiz";
    public static final String SCREEN_TAKE_QUIZ        = "takeQuiz";
    public static final String SCREEN_RESULTS          = "results";
    public static final String SCREEN_EDIT_QUIZ        = "editQuiz";
    public static final String SCREEN_REGISTER         = "register";
    public static final String SCREEN_CREATE_TITLE     = "createTitle"; // ✅ title screen

    private final AppContext context;
    private final CardLayout cardLayout;
    private final JPanel cardPanel;

    private final LoginPanel loginPanel;
    private final MenuPanel menuPanel;
    private final CreateQuizQuestionsPanel createQuizQuestionsPanel;
    private final JoinQuizPanel joinQuizPanel;
    private final TakeQuizPanel takeQuizPanel;
    private final QuizResultPanel quizResultPanel;
    private final EditQuizPanel editQuizPanel;
    private final CreateAccountPanel createAccountPanel;

    // ✅ YENİ: Quiz başlığı ekranı alanı
    private final CreateQuizTitlePanel createQuizTitlePanel;

    public MainFrame(AppContext context) {
        super("Online Exam System");
        this.context = context;

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Panelleri oluştur
        loginPanel = new LoginPanel(context, this);
        menuPanel = new MenuPanel(context, this);
        createQuizQuestionsPanel = new CreateQuizQuestionsPanel(context, this);
        joinQuizPanel = new JoinQuizPanel(context, this);
        takeQuizPanel = new TakeQuizPanel(context, this);
        quizResultPanel = new QuizResultPanel(context, this);
        editQuizPanel = new EditQuizPanel(context, this);
        createAccountPanel = new CreateAccountPanel(context, this);

        // ✅ YENİ: CreateQuizTitlePanel’i oluştur
        createQuizTitlePanel = new CreateQuizTitlePanel(context, this);

        // CardLayout'a ekle
        cardPanel.add(loginPanel, SCREEN_LOGIN);
        cardPanel.add(menuPanel, SCREEN_MENU);
        cardPanel.add(createQuizQuestionsPanel, SCREEN_CREATE_QUESTIONS);
        cardPanel.add(joinQuizPanel, SCREEN_JOIN_QUIZ);
        cardPanel.add(takeQuizPanel, SCREEN_TAKE_QUIZ);
        cardPanel.add(quizResultPanel, SCREEN_RESULTS);
        cardPanel.add(editQuizPanel, SCREEN_EDIT_QUIZ);
        cardPanel.add(createAccountPanel, SCREEN_REGISTER);

        // ✅ YENİ: Title ekranını da CardLayout’a ekliyoruz
        cardPanel.add(createQuizTitlePanel, SCREEN_CREATE_TITLE);

        setContentPane(cardPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);

        // UYGULAMA HER ZAMAN LOGIN EKRANIYLA BAŞLASIN
        context.setCurrentUserEmail(null);   // güvenlik için
        showScreen(SCREEN_LOGIN);
    }

    @Override
    public void showScreen(String name) {
        if (SCREEN_JOIN_QUIZ.equals(name)) {
            joinQuizPanel.reloadQuizzes();
        } else if (SCREEN_TAKE_QUIZ.equals(name)) {
            takeQuizPanel.reloadQuiz();
        } else if (SCREEN_RESULTS.equals(name)) {
            quizResultPanel.reloadResults();
        } else if (SCREEN_EDIT_QUIZ.equals(name)) {
            editQuizPanel.reloadQuiz();
        }
        cardLayout.show(cardPanel, name);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AppContext context = new AppContext(); // users & quizzes dosyadan yüklenecek
            MainFrame frame = new MainFrame(context);
            frame.setVisible(true);
        });
    }
}
