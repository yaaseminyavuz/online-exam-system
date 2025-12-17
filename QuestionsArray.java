package OnlineExam;
import java.util.Random;

public class QuestionsArray {
    private Question[] questions;
    private int size;

    public QuestionsArray(QuestionList list) {
        this.size = list.getSize();
        this.questions = new Question[size];
        FillingArray(list);
    }

    private void FillingArray(QuestionList list) {
        Node current = list.getHead();
        int index = 0;
        while (current != null) {
            questions[index] = current.getData();
            current = current.getNext();
            index++;
        }
    }

    public void Shuffle() {
        Random rand = new Random();
        for (int i = size - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            Question temp = questions[i];
            questions[i] = questions[j];
            questions[j] = temp;
        }
    }

    public Question[] getArray() { return questions; }
    public int getSize() { return size; }
}
