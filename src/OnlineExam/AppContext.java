package OnlineExam;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

public class AppContext {

    // email -> password
    private Map<String, String> users = new HashMap<>();

    // quizTitle -> Quiz
    private Map<String, Quiz> quizzes = new HashMap<>();

    private String currentUserEmail;
    private Quiz currentQuiz;      // şu an çözülen quiz
    private Quiz quizToEdit;       // düzenlenecek quiz

    // Son çözülen quizde işaretlenen seçeneklerin index'leri
    private int[] lastSelectedOptions;

    // Son giriş yapan kullanıcının maili (remember me)
    private String lastLoggedInEmail;

    // Kalıcı kayıt için dosya
    private static final String DATA_FILE = "exam-data.ser";

    public AppContext() {
        // Var olan data varsa yükle
        loadFromFile();

        // Hiç user yoksa test kullanıcısı ekle
        if (users.isEmpty()) {
            users.put("yasemin@example.com", "1234");
        }
    }

    // ---- USERS ----
    public Map<String, String> getUsers() {
        return users;
    }

    /** Yeni kullanıcı eklemek için helper (true: başarı, false: hata) */
    public boolean addUser(String email, String password) {
        if (email == null || email.isEmpty() || password == null || password.isEmpty()) {
            return false;
        }
        if (users.containsKey(email)) {
            return false;
        }
        users.put(email, password);
        saveToFile(); // kalıcılaştır
        return true;
    }

    // ---- QUIZ LIST MANAGEMENT ----
    public Map<String, Quiz> getQuizzes() {
        return quizzes;
    }

    public Collection<Quiz> getAllQuizzes() {
        return quizzes.values();
    }

    public void addQuiz(Quiz quiz) {
        if (quiz != null && quiz.getTitle() != null && !quiz.getTitle().isEmpty()) {
            quizzes.put(quiz.getTitle(), quiz);
            saveToFile(); // quiz eklenince kaydet
        }
    }

    public void removeQuiz(Quiz quiz) {
        if (quiz != null && quiz.getTitle() != null) {
            quizzes.remove(quiz.getTitle());
            saveToFile(); // silince kaydet
        }
    }

    public Quiz getQuizByTitle(String title) {
        if (title == null) return null;
        return quizzes.get(title);
    }

    // ---- CURRENT USER ----
    public String getCurrentUserEmail() {
        return currentUserEmail;
    }

    public void setCurrentUserEmail(String currentUserEmail) {
        this.currentUserEmail = currentUserEmail;
    }

    // Last logged in user (remember me)
    public String getLastLoggedInEmail() {
        return lastLoggedInEmail;
    }

    public void setLastLoggedInEmail(String lastLoggedInEmail) {
        this.lastLoggedInEmail = lastLoggedInEmail;
        saveToFile(); // her güncellemede kaydet
    }

    // ---- CURRENT QUIZ ----
    public Quiz getCurrentQuiz() {
        return currentQuiz;
    }

    public void setCurrentQuiz(Quiz currentQuiz) {
        this.currentQuiz = currentQuiz;
    }

    // ---- QUIZ TO EDIT ----
    public Quiz getQuizToEdit() {
        return quizToEdit;
    }

    public void setQuizToEdit(Quiz quizToEdit) {
        this.quizToEdit = quizToEdit;
    }

    // ---- LAST SELECTED OPTIONS (RESULT SCREEN) ----
    public int[] getLastSelectedOptions() {
        return lastSelectedOptions;
    }

    public void setLastSelectedOptions(int[] lastSelectedOptions) {
        this.lastSelectedOptions = lastSelectedOptions;
    }

    // ================================
    //  KALICI KAYIT / YÜKLEME KISMI
    // ================================

    @SuppressWarnings("unchecked")
    public void loadFromFile() {
        File f = new File(DATA_FILE);
        if (!f.exists()) {
            return; // ilk çalıştırma olabilir
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Object usersObj = ois.readObject();
            Object quizzesObj = ois.readObject();
            Object lastUserObj = ois.readObject();

            if (usersObj instanceof Map) {
                users = (Map<String, String>) usersObj;
            }
            if (quizzesObj instanceof Map) {
                quizzes = (Map<String, Quiz>) quizzesObj;
            }
            if (lastUserObj instanceof String) {
                lastLoggedInEmail = (String) lastUserObj;
            }
        } catch (Exception e) {
            e.printStackTrace();
            // dosya bozuksa vs. en kötü yeni data ile devam eder
        }
    }

    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(users);
            oos.writeObject(quizzes);
            oos.writeObject(lastLoggedInEmail);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
