// Holds the details and score of the person taking the quiz.
public class Student {
    private String name;
    private int score;

    public Student(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public int getScore()   { return score; }

    public void addScore(int marks) {
        score += marks;
    }
}
