import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class quizframe extends JFrame {
    private List<question> questions;
    private int currentIndex = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JRadioButton opt1, opt2, opt3, opt4;
    private ButtonGroup optionsGroup;
    private JButton nextButton;

    public quizframe() {
        questions = new ArrayList<>();
        questions.add(new question(
            "What is the capital of India?",
            "Mumbai", "Delhi", "Kolkata", "Chennai", 2
        ));
        questions.add(new question(
            "Java is a:",
            "OS", "Database", "Programming Language", "Browser", 3
        ));

        setTitle("Quiz - Simple Online Quiz Portal");
        setSize(500, 300);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        questionLabel = new JLabel();
        add(questionLabel, BorderLayout.NORTH);

        JPanel optionsPanel = new JPanel(new GridLayout(4, 1));
        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();
        optionsGroup = new ButtonGroup();
        optionsGroup.add(opt1);
        optionsGroup.add(opt2);
        optionsGroup.add(opt3);
        optionsGroup.add(opt4);
        optionsPanel.add(opt1);
        optionsPanel.add(opt2);
        optionsPanel.add(opt3);
        optionsPanel.add(opt4);
        add(optionsPanel, BorderLayout.CENTER);

        nextButton = new JButton("Next");
        add(nextButton, BorderLayout.SOUTH);

        nextButton.addActionListener(e -> nextQuestion());

        loadQuestion();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadQuestion() {
        if (currentIndex < questions.size()) {
            question q = questions.get(currentIndex);
            questionLabel.setText("Q" + (currentIndex + 1) + ": " + q.question);
            opt1.setText(q.option1);
            opt2.setText(q.option2);
            opt3.setText(q.option3);
            opt4.setText(q.option4);
            optionsGroup.clearSelection();
        } else {
            new resultframe(score);
            dispose();
        }
    }

    private void nextQuestion() {
        question q = questions.get(currentIndex);
        int selected = 0;
        if (opt1.isSelected()) selected = 1;
        if (opt2.isSelected()) selected = 2;
        if (opt3.isSelected()) selected = 3;
        if (opt4.isSelected()) selected = 4;

        if (selected == q.correctAnswer) {
            score++;
        }
        currentIndex++;
        loadQuestion();
    }
}
