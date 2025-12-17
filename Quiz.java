package OnlineExam;
import java.io.Serializable;

public class Quiz implements Serializable {
    private String id;
    private String title;
    private String authorEmail;
    private QuestionList questions;

    public Quiz(String title) {
        this.title = title;
        this.questions = new QuestionList();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthorEmail() { return authorEmail; }
    public void setAuthorEmail(String authorEmail) { this.authorEmail = authorEmail; }
    public QuestionList getQuestions() { return questions; }
    
    public void addQuestion(Question q) {
        questions.insertAtEnd(q);
    }
}
