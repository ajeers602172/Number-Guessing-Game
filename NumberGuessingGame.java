import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class NumberGuessingGame extends JFrame implements ActionListener {

    Random random = new Random();
    int secretNumber = random.nextInt(100) + 1;
    int attempts = 0;

    JLabel titleLabel;
    JLabel resultLabel;
    JTextField guessField;
    JButton guessButton;
    JButton newGameButton;

    public NumberGuessingGame() {

        setTitle("Number Guessing Game");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        titleLabel = new JLabel("Guess a number between 1 and 100");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.BLUE);
        guessField = new JTextField(10);
        guessButton = new JButton("Guess");
        newGameButton = new JButton("New Game");
        resultLabel = new JLabel(" ");

        guessButton.addActionListener(this);
        newGameButton.addActionListener(this);

        add(titleLabel);
        add(guessField);
        add(guessButton);
        add(newGameButton);
        add(resultLabel);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == guessButton) {

            try {
                int guess = Integer.parseInt(guessField.getText());
                attempts++;

                if (guess < secretNumber) {
                    resultLabel.setText("Too Low!");
                }
                else if (guess > secretNumber) {
                    resultLabel.setText("Too High!");
                }
                else {
                    resultLabel.setText(
                        "Correct! Attempts: " + attempts
                    );
                }

            } catch (NumberFormatException ex) {
                resultLabel.setText("Enter a valid number!");
            }
        }

        if (e.getSource() == newGameButton) {
            secretNumber = random.nextInt(100) + 1;
            attempts = 0;
            guessField.setText("");
            resultLabel.setText("New Game Started!");
        }
    }

    public static void main(String[] args) {
        new NumberGuessingGame();
    }
}