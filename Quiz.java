import java.util.ArrayList;
import java.util.Scanner;

// Manages the list of questions and runs the quiz.
public class Quiz {
    private ArrayList<Question> questions = new ArrayList<>();

    public void addQuestion(Question q) {
        questions.add(q);
    }

    public int getTotalMarks() {
        int total = 0;
        for (Question q : questions) {
            total += q.getMarks();
        }
        return total;
    }

    public void start(Student student, Scanner sc) {
        int number = 1;
        for (Question q : questions) {
            System.out.println("\nQ" + number + ". ");
            q.display();                       // polymorphic call
            System.out.print("Your answer: ");
            String answer = sc.nextLine();

            if (q.checkAnswer(answer)) {       // polymorphic call
                System.out.println("Correct!");
                student.addScore(q.getMarks());
            } else {
                System.out.println("Wrong answer.");
            }
            number++;
        }
    }

    public void showResult(Student student) {
        int total = getTotalMarks();
        double percentage = (student.getScore() * 100.0) / total;

        System.out.println("\n========== RESULT ==========");
        System.out.println("Name       : " + student.getName());
        System.out.println("Score      : " + student.getScore() + " / " + total);
        System.out.printf("Percentage : %.2f%%%n", percentage);
        System.out.println("Result     : " + (percentage >= 40 ? "PASS" : "FAIL"));
        System.out.println("============================");
    }
}
