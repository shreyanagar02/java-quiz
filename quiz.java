import java.util.*;

public class quiz {
    List<question> questions = new ArrayList<>();
    result result = new result();

    public quiz() {
        questions.add(new question(
            "What is the capital of India?",
            "1. Mumbai", "2. Delhi", "3. Kolkata", "4. Chennai", 2
        ));
        questions.add(new question(
            "Java is a:",
            "1. OS", "2. Database", "3. Programming Language", "4. Browser", 3
        ));
    }

    public void start() {
        Scanner sc = new Scanner(System.in);
        for (question q : questions) {
            System.out.println("\n" + q.question);
            System.out.println(q.option1);
            System.out.println(q.option2);
            System.out.println(q.option3);
            System.out.println(q.option4);
            System.out.print("Enter option (1-4): ");
            int ans = sc.nextInt();
            if (ans == q.correctAnswer) {
                result.addScore(1);
            }
        }
        result.showresult();
    }
}
