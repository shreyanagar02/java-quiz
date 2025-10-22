public class result {
    private int score;

    public result() {
        this.score = 0;
    }

    public void addScore(int marks) {
        score += marks;
    }

    public void showresult() {
        System.out.println("\n--- Quiz Result ---");
        System.out.println("Your Score: " + score);
    }
}
