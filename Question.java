// Abstract base class: common data and behaviour for every question type.
public abstract class Question {
    private String text;   // encapsulation: private fields
    private int marks;

    public Question(String text, int marks) {
        this.text = text;
        this.marks = marks;
    }

    public String getText() { return text; }
    public int getMarks()   { return marks; }

    // Each question type displays itself differently (polymorphism)
    public abstract void display();

    // Each question type decides how an answer is checked
    public abstract boolean checkAnswer(String answer);
}
