// Inheritance: a question with four options (A-D).
public class MultipleChoiceQuestion extends Question {
    private String[] options;
    private char correctOption;   // 'A', 'B', 'C' or 'D'

    public MultipleChoiceQuestion(String text, int marks, String[] options, char correctOption) {
        super(text, marks);
        this.options = options;
        this.correctOption = Character.toUpperCase(correctOption);
    }

    @Override
    public void display() {
        System.out.println(getText() + " (" + getMarks() + " mark)");
        char label = 'A';
        for (String option : options) {
            System.out.println("  " + label + ". " + option);
            label++;
        }
    }

    @Override
    public boolean checkAnswer(String answer) {
        return answer.trim().length() == 1
                && Character.toUpperCase(answer.trim().charAt(0)) == correctOption;
    }
}
