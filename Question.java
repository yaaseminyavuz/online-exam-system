package OnlineExam;
import java.io.Serializable;

public class Question implements Serializable {
    private String Question;
    private String A;
    private String B;
    private String C;
    private String D;
    private char answer;
    private int time;

    public Question(String Question, String A, String B, String C, String D, char answer, int time){
        this.Question = Question;
        this.A = A;
        this.B = B;
        this.C = C;
        this.D = D;
        this.answer = answer;
        this.time = time;
    }

    public String getQuestion() { return Question; }
    public void setQuestion(String q) { Question = q; }
    public String getA() { return A; }
    public void setA(String a) { A = a; }
    public String getB() { return B; }
    public void setB(String b) { B = b; }
    public String getC() { return C; }
    public void setC(String c) { C = c; }
    public String getD() { return D; }
    public void setD(String d) { D = d; }
    public char getAnswer() { return answer; }
    public void setAnswer(char ans) { answer = ans; }
    public int getTime() { return time; }
    public void setTime(int t) { time = t; }
}
