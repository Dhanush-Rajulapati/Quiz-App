import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== JAVA QUIZ APPLICATION =====");
        System.out.print("Enter your name: ");
        Student student = new Student(sc.nextLine());

        Quiz quiz = new Quiz();
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which keyword is used to inherit a class in Java?", 1,
                new String[]{"implements", "extends", "inherits", "super"}, 'B'));
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which concept hides data using private fields?", 1,
                new String[]{"Polymorphism", "Inheritance", "Encapsulation", "Abstraction"}, 'C'));
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which method is the entry point of a Java program?", 1,
                new String[]{"start()", "main()", "run()", "init()"}, 'B'));
        quiz.addQuestion(new TrueFalseQuestion(
                "An abstract class can be instantiated directly.", 1, false));
        quiz.addQuestion(new TrueFalseQuestion(
                "Method overriding is an example of runtime polymorphism.", 1, true));
        quiz.addQuestion(new MultipleChoiceQuestion(
                "Which of the following is NOT a Java access modifier?", 1,
                new String[]{"public", "private", "protected", "package"}, 'D'
        ));
        quiz.start(student, sc);
        quiz.showResult(student);
        sc.close();
    }
}
