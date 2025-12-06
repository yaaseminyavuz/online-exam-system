package OnlineExam;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Quiz implements Serializable {

    private static final long serialVersionUID = 1L;

    private String title;
    private String ownerEmail; // QUIZİ OLUŞTURAN KULLANICI
    private List<Question> questions = new ArrayList<>();

    public Quiz(String title, String ownerEmail) {
        this.title = title;
        this.ownerEmail = ownerEmail;
    }

    // Eğer bir yerde eski constructor kullanıyorsan:
    public Quiz(String title) {
        this(title, null);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void addQuestion(Question q) {
        questions.add(q);
    }
}
