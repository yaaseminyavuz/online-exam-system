package OnlineExam;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AppContext {
    private List<User> users = new ArrayList<>();
    
    private static final String USER_FOLDER = "userdata";
    private static final String USER_FILE = "data.txt";
    private static final String QUIZ_FOLDER = "quizdata";

    private String currentUserEmail;
    private Quiz currentQuiz;         
    
    // Exam State
    private Question[] examQuestions; 
    private char[] userAnswers;
    private int currentQuestionIndex; 
    private int currentScore;
    
    // Navigation/Edit State
    private int currentReviewIndex = 0; // For Review Detail Page
    private int editingIndex = -1;      // -1 = New, >=0 = Edit Index

    public AppContext() {
        loadUsersFromFile();
    }

    // --- AUTH ---
    public boolean login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                currentUserEmail = u.getEmail();
                return true;
            }
        }
        return false;
    }

    public boolean register(String username, String email, String password) {
        for (User u : users) {
            if (u.getUsername().equals(username) || u.getEmail().equals(email)) return false;
        }
        User newUser = new User(username, email, password);
        users.add(newUser);
        appendUserToFile(newUser);
        return true;
    }

    // --- QUIZ IO ---
    public String saveCurrentQuiz() {
        if (currentQuiz == null) return null;

        String id = currentQuiz.getId();
        if (id == null || id.isEmpty()) {
            Random rand = new Random();
            id = String.valueOf(1000 + rand.nextInt(9000));
            currentQuiz.setId(id);
        }
        
        currentQuiz.setAuthorEmail(currentUserEmail); 
        
        File folder = new File(QUIZ_FOLDER);
        if (!folder.exists()) folder.mkdir();
        File file = new File(folder, id + ".txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write("Quiz Name:\"" + currentQuiz.getTitle() + "\""); bw.newLine();
            bw.write("Author:\"" + currentUserEmail + "\""); bw.newLine();
            bw.newLine();

            Node current = currentQuiz.getQuestions().getHead();
            while (current != null) {
                Question q = current.getData();
                bw.write("Q:\"" + q.getQuestion() + "\""); bw.newLine();
                bw.write("A:\"" + q.getA() + "\""); bw.newLine();
                bw.write("B:\"" + q.getB() + "\""); bw.newLine();
                bw.write("C:\"" + q.getC() + "\""); bw.newLine();
                bw.write("D:\"" + q.getD() + "\""); bw.newLine();
                bw.write("ans:\"" + q.getAnswer() + "\""); bw.newLine();
                bw.write("T:\"" + q.getTime() + "\""); bw.newLine(); 
                bw.newLine();
                current = current.getNext();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
        return id;
    }

    public boolean loadQuizToPlay(String id) {
        Quiz q = parseQuizFromFile(id);
        if (q == null) return false;

        QuestionsArray qa = new QuestionsArray(q.getQuestions());
        qa.Shuffle();
        
        this.examQuestions = qa.getArray();
        this.userAnswers = new char[this.examQuestions.length];
        this.currentQuestionIndex = 0;
        this.currentScore = 0;
        return true;
    }

    public boolean loadQuizToEdit(String id) {
        Quiz q = parseQuizFromFile(id);
        if (q == null) return false;
        if (q.getAuthorEmail() != null && !q.getAuthorEmail().equals(currentUserEmail)) {
            return false;
        }
        this.currentQuiz = q;
        this.editingIndex = -1; // Reset to add mode initially
        return true;
    }

    private Quiz parseQuizFromFile(String id) {
        File file = new File(QUIZ_FOLDER, id + ".txt");
        if (!file.exists()) return null;

        Quiz loadedQuiz = new Quiz("Temp");
        loadedQuiz.setId(id);
        
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line, tQ=null, tA=null, tB=null, tC=null, tD=null;
            char tAns = ' ';
            int tTime = 15;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.startsWith("Quiz Name:")) loadedQuiz.setTitle(extractValue(line));
                else if (line.startsWith("Author:")) loadedQuiz.setAuthorEmail(extractValue(line));
                else if (line.startsWith("Q:")) tQ = extractValue(line);
                else if (line.startsWith("A:")) tA = extractValue(line);
                else if (line.startsWith("B:")) tB = extractValue(line);
                else if (line.startsWith("C:")) tC = extractValue(line);
                else if (line.startsWith("D:")) tD = extractValue(line);
                else if (line.startsWith("ans:")) {
                    String s = extractValue(line);
                    if (!s.isEmpty()) tAns = s.charAt(0);
                }
                else if (line.startsWith("T:")) { 
                    try { tTime = Integer.parseInt(extractValue(line)); } catch (Exception e) { tTime = 15; }
                    
                    if (tQ != null) {
                        loadedQuiz.addQuestion(new Question(tQ, tA, tB, tC, tD, tAns, tTime));
                        tQ=null; tA=null; tB=null; tC=null; tD=null; tAns=' '; tTime=15;
                    }
                }
            }
        } catch (IOException e) { return null; }
        return loadedQuiz;
    }

    // --- EXAM STATE ---
    public Question getCurrentExamQuestion() {
        if (examQuestions == null || currentQuestionIndex >= examQuestions.length) return null;
        return examQuestions[currentQuestionIndex];
    }
    
    public void submitAnswer(char selected) {
        if (currentQuestionIndex < userAnswers.length) {
            userAnswers[currentQuestionIndex] = selected;
        }
        Question q = getCurrentExamQuestion();
        if (q != null && q.getAnswer() == selected) {
            currentScore++;
        }
        currentQuestionIndex++;
    }
    
    public boolean isExamFinished() {
        return examQuestions == null || currentQuestionIndex >= examQuestions.length;
    }
    
    public int getScore() { return currentScore; }
    public int getTotalQuestions() { return examQuestions == null ? 0 : examQuestions.length; }
    public Question[] getExamQuestions() { return examQuestions; }
    public char[] getUserAnswers() { return userAnswers; }

    // --- STATE MANAGEMENT HELPERS ---
    public int getCurrentReviewIndex() { return currentReviewIndex; }
    public void setCurrentReviewIndex(int i) { this.currentReviewIndex = i; }
    
    public int getEditingIndex() { return editingIndex; }
    public void setEditingIndex(int i) { this.editingIndex = i; }

    public String extractValue(String line) {
        int firstQuote = line.indexOf("\"");
        int lastQuote = line.lastIndexOf("\"");
        if (firstQuote != -1 && lastQuote != -1 && lastQuote > firstQuote) {
            return line.substring(firstQuote + 1, lastQuote);
        }
        return "";
    }

    private void loadUsersFromFile() {
        File folder = new File(USER_FOLDER);
        File file = new File(folder, USER_FILE);
        if (!folder.exists()) folder.mkdir();
        if (!file.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line, u=null, e=null, p=null;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.startsWith("username:")) u = extractValue(line);
                else if (line.startsWith("useremail:")) e = extractValue(line);
                else if (line.startsWith("password:")) p = extractValue(line);
                if (u!=null && e!=null && p!=null) {
                    users.add(new User(u, e, p));
                    u=null; e=null; p=null;
                }
            }
        } catch (IOException ex) { ex.printStackTrace(); }
    }

    private void appendUserToFile(User u) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(new File(USER_FOLDER, USER_FILE), true))) {
            bw.write("username:\"" + u.getUsername() + "\""); bw.newLine();
            bw.write("useremail:\"" + u.getEmail() + "\""); bw.newLine();
            bw.write("password:\"" + u.getPassword() + "\""); bw.newLine();
            bw.newLine();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public Quiz getCurrentQuiz() { return currentQuiz; }
    public void setCurrentQuiz(Quiz currentQuiz) { this.currentQuiz = currentQuiz; }
    public void setCurrentUserEmail(String e) { this.currentUserEmail = e; }
    public String getCurrentUserEmail() { return currentUserEmail; }
}
