package OnlineExam;

import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {

    private final AppContext context;
    private final ScreenNavigator navigator;

    public MenuPanel(AppContext context, ScreenNavigator navigator) {
        this.context = context;
        this.navigator = navigator;

        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        Font titleFont = new Font("Segoe UI", Font.BOLD, 24);
        Font buttonFont = new Font("Segoe UI", Font.BOLD, 16);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Online Exam - Menu", SwingConstants.CENTER);
        titleLabel.setFont(titleFont);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        add(titleLabel, gbc);

        JButton createQuizButton = new JButton("Create Quiz");
        JButton joinQuizButton = new JButton("Join Quiz");
        JButton logoutButton = new JButton("Logout");

        createQuizButton.setFont(buttonFont);
        joinQuizButton.setFont(buttonFont);
        logoutButton.setFont(buttonFont);

        Dimension btnSize = new Dimension(220, 45);
        createQuizButton.setPreferredSize(btnSize);
        joinQuizButton.setPreferredSize(btnSize);
        logoutButton.setPreferredSize(btnSize);

        gbc.gridy = 1;
        add(createQuizButton, gbc);

        gbc.gridy = 2;
        add(joinQuizButton, gbc);

        gbc.gridy = 3;
        add(logoutButton, gbc);

        createQuizButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_CREATE_QUESTIONS)
        );


        joinQuizButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_JOIN_QUIZ)
        );

        logoutButton.addActionListener(e ->
                navigator.showScreen(MainFrame.SCREEN_LOGIN)
        );
    }
}
