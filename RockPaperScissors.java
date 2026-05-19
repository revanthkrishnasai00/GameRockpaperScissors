import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class RockPaperScissors extends JFrame implements ActionListener {

    JButton rockButton, paperButton, scissorsButton;

    JLabel resultLabel, computerChoiceLabel;

    Random random = new Random();

    public RockPaperScissors() {

        setTitle("Rock Paper Scissors");
        setSize(400, 300);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Buttons
        rockButton = new JButton("Rock");
        paperButton = new JButton("Paper");
        scissorsButton = new JButton("Scissors");

        // Labels
        resultLabel = new JLabel("Choose Rock, Paper, or Scissors");
        computerChoiceLabel = new JLabel("");

        // Add listeners
        rockButton.addActionListener(this);
        paperButton.addActionListener(this);
        scissorsButton.addActionListener(this);

        // Add components
        add(rockButton);
        add(paperButton);
        add(scissorsButton);

        add(resultLabel);
        add(computerChoiceLabel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        for(int game=0;game<3;game++){
            int userChoice = 0;

            if (e.getSource() == rockButton) {
                userChoice = 0;
            }
            else if (e.getSource() == paperButton) {
                userChoice = 1;
            }
            else if (e.getSource() == scissorsButton) {
                userChoice = 2;
            }

            int computerChoice = random.nextInt(3);

            String[] choices = {"Rock", "Paper", "Scissors"};

            computerChoiceLabel.setText(
                    "Computer chose: " + choices[computerChoice]
            );

            // Game Logic
            if (userChoice == computerChoice) {
                resultLabel.setText("Draw!");
            }
            else if (
                    (userChoice == 0 && computerChoice == 2) ||
                            (userChoice == 1 && computerChoice == 0) ||
                            (userChoice == 2 && computerChoice == 1)
            ) {
                resultLabel.setText("You Win!");
            }
            else {
                resultLabel.setText("Computer Wins!");
            }
        }


        }



    public static void main(String[] args) {
        new RockPaperScissors();
    }
}