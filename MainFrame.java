package OnlineExam;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame implements ScreenNavigator {
    // Core Screens
    public static final String SCREEN_START            = "start";
    public static final String SCREEN_LOGIN            = "login";
    public static final String SCREEN_REGISTER         = "register";
    public static final String SCREEN_JOIN_BY_ID       = "joinById";
    public static final String SCREEN_MENU             = "menu";
    
    // Editor Screens
    public static final String SCREEN_CREATE_TITLE     = "createTitle";
    public static final String SCREEN_EDITOR           = "editor"; // Replaces CreateQuizQuestion
    public static final String SCREEN_EDITOR_LIST      = "editorList";
    public static final String SCREEN_QUIZ_LIST        = "quizList"; // For "Edit Quizzes"
    
    // Exam Screens
    public static final String SCREEN_TAKE_QUIZ        = "takeQuiz";
    public static final String SCREEN_SCORE            = "score";
    public static final String SCREEN_REVIEW_LIST      = "reviewList";   // New
    public static final String SCREEN_REVIEW_DETAIL    = "reviewDetail"; // New

    private AppContext context;
    private CardLayout cardLayout;
    private JPanel cardPanel;

    // Panels
    private StartPanel startPanel;
    private LoginPanel loginPanel;
    private CreateAccountPanel registerPanel;
    private JoinByIdPanel joinByIdPanel;
    private MenuPanel menuPanel;
    private CreateQuizTitlePanel createQuizTitlePanel;
    private CreateQuizQuestionsPanel editorPanel;
    private EditorListPanel editorListPanel;
    private QuizListPanel quizListPanel;
    private TakeQuizPanel takeQuizPanel;
    private ScorePanel scorePanel;
    private ReviewListPanel reviewListPanel;
    private ReviewDetailPanel reviewDetailPanel;

    public MainFrame(AppContext context) {
        super("Online Exam System");
        this.context = context;

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Initialize
        startPanel = new StartPanel(context, this);
        loginPanel = new LoginPanel(context, this);
        registerPanel = new CreateAccountPanel(context, this);
        joinByIdPanel = new JoinByIdPanel(context, this);
        menuPanel = new MenuPanel(context, this);
        createQuizTitlePanel = new CreateQuizTitlePanel(context, this);
        editorPanel = new CreateQuizQuestionsPanel(context, this);
        editorListPanel = new EditorListPanel(context, this);
        quizListPanel = new QuizListPanel(context, this);
        takeQuizPanel = new TakeQuizPanel(context, this);
        scorePanel = new ScorePanel(context, this);
        reviewListPanel = new ReviewListPanel(context, this);
        reviewDetailPanel = new ReviewDetailPanel(context, this);

        // Add to Cards
        cardPanel.add(startPanel, SCREEN_START);
        cardPanel.add(loginPanel, SCREEN_LOGIN);
        cardPanel.add(registerPanel, SCREEN_REGISTER);
        cardPanel.add(joinByIdPanel, SCREEN_JOIN_BY_ID);
        cardPanel.add(menuPanel, SCREEN_MENU);
        cardPanel.add(createQuizTitlePanel, SCREEN_CREATE_TITLE);
        cardPanel.add(editorPanel, SCREEN_EDITOR);
        cardPanel.add(editorListPanel, SCREEN_EDITOR_LIST);
        cardPanel.add(quizListPanel, SCREEN_QUIZ_LIST);
        cardPanel.add(takeQuizPanel, SCREEN_TAKE_QUIZ);
        cardPanel.add(scorePanel, SCREEN_SCORE);
        cardPanel.add(reviewListPanel, SCREEN_REVIEW_LIST);
        cardPanel.add(reviewDetailPanel, SCREEN_REVIEW_DETAIL);

        setContentPane(cardPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        showScreen(SCREEN_START);
    }

    @Override
    public void showScreen(String name) {
        // Refresh specific screens before showing
        if (name.equals(SCREEN_EDITOR_LIST)) editorListPanel.refreshList();
        if (name.equals(SCREEN_EDITOR)) editorPanel.loadCurrentState();
        if (name.equals(SCREEN_QUIZ_LIST)) quizListPanel.refreshList();
        if (name.equals(SCREEN_TAKE_QUIZ)) takeQuizPanel.startQuiz();
        if (name.equals(SCREEN_SCORE)) scorePanel.updateScore();
        if (name.equals(SCREEN_REVIEW_LIST)) reviewListPanel.refreshList();
        if (name.equals(SCREEN_REVIEW_DETAIL)) reviewDetailPanel.refreshDetail();
        
        cardLayout.show(cardPanel, name);
    }
}
