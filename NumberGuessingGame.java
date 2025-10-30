import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class NumberGuessingGame extends JFrame {
    private int targetNumber;
    private int attempts;
    private JTextField guessField;
    private JLabel feedbackLabel;
    private JButton guessButton;
    private JButton resetButton;

    public NumberGuessingGame() {
        // Set up the frame
        setTitle("Number Guessing Game");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Initialize game state
        Random random = new Random();
        targetNumber = random.nextInt(100) + 1;  // Random number between 1 and 100
        attempts = 0;

        // GUI Components
        JLabel instructionLabel = new JLabel("I'm thinking of a number between 1 and 100. Guess it!");
        add(instructionLabel);

        guessField = new JTextField(10);
        add(guessField);

        guessButton = new JButton("Guess");
        add(guessButton);

        feedbackLabel = new JLabel("");
        add(feedbackLabel);

        resetButton = new JButton("Play Again");
        resetButton.setEnabled(false);  // Initially disabled
        add(resetButton);

        // Action Listeners
        guessButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                checkGuess();
            }
        });

        resetButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                resetGame();
            }
        });
    }

    private void checkGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText());
            attempts++;

            if (guess < targetNumber) {
                feedbackLabel.setText("Too low! Attempts: " + attempts);
            } else if (guess > targetNumber) {
                feedbackLabel.setText("Too high! Attempts: " + attempts);
            } else {
                JOptionPane.showMessageDialog(this, "Congratulations! You guessed it in " + attempts + " attempts!");
                guessButton.setEnabled(false);
                resetButton.setEnabled(true);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
        guessField.setText("");  // Clear the input field
    }

    private void resetGame() {
        Random random = new Random();
        targetNumber = random.nextInt(100) + 1;
        attempts = 0;
        feedbackLabel.setText("");
        guessButton.setEnabled(true);
        resetButton.setEnabled(false);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NumberGuessingGame game = new NumberGuessingGame();
            game.setVisible(true);
        });
    }
}