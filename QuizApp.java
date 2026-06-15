import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class QuizApp extends JFrame implements ActionListener {

    String[][] questions = {
        {"Who developed Java?", "Microsoft", "Sun Microsystems", "Google", "IBM"},
        {"Which keyword is used to create an object?", "create", "new", "make", "object"},
        {"Which method is the entry point of Java?", "run()", "start()", "main()", "execute()"},
        {"Which collection does not allow duplicates?", "ArrayList", "LinkedList", "HashSet", "Vector"},
        {"Java is a ?", "Programming Language", "Database", "Operating System", "Browser"}
    };

    int[] answers = {2, 2, 3, 3, 1};

    JLabel questionLabel;
    JRadioButton option1, option2, option3, option4;
    ButtonGroup group;
    JButton nextButton;

    int currentQuestion = 0;
    int score = 0;

    QuizApp() {

        setTitle("Java Quiz Application");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        questionLabel = new JLabel();
        questionLabel.setBounds(50, 30, 500, 30);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));

        option1 = new JRadioButton();
        option2 = new JRadioButton();
        option3 = new JRadioButton();
        option4 = new JRadioButton();

        option1.setBounds(50, 90, 300, 30);
        option2.setBounds(50, 130, 300, 30);
        option3.setBounds(50, 170, 300, 30);
        option4.setBounds(50, 210, 300, 30);

        group = new ButtonGroup();
        group.add(option1);
        group.add(option2);
        group.add(option3);
        group.add(option4);

        nextButton = new JButton("Next");
        nextButton.setBounds(220, 280, 100, 40);
        nextButton.addActionListener(this);

        add(questionLabel);
        add(option1);
        add(option2);
        add(option3);
        add(option4);
        add(nextButton);

        loadQuestion();

        setVisible(true);
    }

    void loadQuestion() {

        group.clearSelection();

        questionLabel.setText(
            "Q" + (currentQuestion + 1) + ". " +
            questions[currentQuestion][0]
        );

        option1.setText(questions[currentQuestion][1]);
        option2.setText(questions[currentQuestion][2]);
        option3.setText(questions[currentQuestion][3]);
        option4.setText(questions[currentQuestion][4]);
    }

    public void actionPerformed(ActionEvent e) {

        int selectedAnswer = 0;

        if(option1.isSelected()) selectedAnswer = 1;
        if(option2.isSelected()) selectedAnswer = 2;
        if(option3.isSelected()) selectedAnswer = 3;
        if(option4.isSelected()) selectedAnswer = 4;

        if(selectedAnswer == answers[currentQuestion]) {
            score++;
        }

        currentQuestion++;

        if(currentQuestion < questions.length) {
            loadQuestion();
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Quiz Completed!\nScore: " + score + "/" + questions.length
            );
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new QuizApp();
    }
}