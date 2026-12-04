// Inheritance: a question with a True/False answer.
public class TrueFalseQuestion extends Question {
    private boolean correctAnswer;

    public TrueFalseQuestion(String text, int marks, boolean correctAnswer) {
        super(text, marks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public void display() {
        System.out.println(getText() + " (" + getMarks() + " mark)");
        System.out.println("  Enter T for True or F for False");
    }

    @Override
    public boolean checkAnswer(String answer) {
        String a = answer.trim().toUpperCase();
        if (a.equals("T")) return correctAnswer;
        if (a.equals("F")) return !correctAnswer;
        return false;
    }
}
