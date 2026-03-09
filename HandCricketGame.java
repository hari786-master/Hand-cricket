import java.util.Scanner;

public class HandCricketGame {
    int computerChoice;
    Cricket p1;
    Cricket computer;
    Scanner input;  // Single shared Scanner

    public static void main(String[] args) {
        HandCricketGame game = new HandCricketGame();
        game.input = new Scanner(System.in);  // Only ONE Scanner for entire game
        System.out.print("Enter Your Name: ");
        String name = game.input.nextLine();
        game.p1 = new Cricket(name);
        game.computer = new Cricket();
        System.out.println("Toss : Choose (Heads or Tails)");
        String toss = game.input.nextLine();
        String tossResult = (Math.random() < .5) ? "heads" : "tails";
        if (toss.equalsIgnoreCase(tossResult)) {
            System.out.println("Toss Won By " + name);
            System.out.println("Select the Option (Batting or Bowling)");
            String playerChoice = game.input.nextLine();
            if (playerChoice.equalsIgnoreCase("Batting")) {
                System.out.println("Player Chose Batting");
                game.playerBatting(false);
                System.out.println("\nTarget For Computer is " + (game.p1.totalRuns + 1));
                game.computerBatting(true);
            } else {
                System.out.println("Player Chose Bowling");
                game.computerBatting(false);
                System.out.println("\nTarget For " + name + " is " + (game.computer.totalRuns + 1));
                game.playerBatting(true);
            }

        } else {
            System.out.println("Toss Won By Computer");
            String comChoice = (Math.random() < .5) ? "Batting" : "Bowling";
            if (comChoice.equalsIgnoreCase("Batting")) {
                System.out.println("Computer Chose Batting");
                game.computerBatting(false);
                System.out.println("\nTarget For " + name + " is " + (game.computer.totalRuns + 1) + "\n");
                game.playerBatting(true);
            } else {
                System.out.println("Computer Chose Bowling");
                game.playerBatting(false);
                System.out.println("\nTarget For Computer is " + (game.p1.totalRuns + 1) + "\n");
                game.computerBatting(true);
            }
        }
        game.displayResult();
        game.input.close();
    }

    int computerChoice() {
        return (int) (Math.random() * 6) + 1;
    }

    // isChasing = true means this player is batting second (chasing a target)
    void playerBatting(boolean isChasing) {
        System.out.println("\n--- " + p1.name + "'s Batting ---");
        while (true) {
            computerChoice = computerChoice();
            System.out.print("Pick Your Score (1-6): ");
            int playerRun = input.nextInt();
            if (playerRun < 1 || playerRun > 6) {
                System.out.println("Pick The Number Between 1 to 6");
                continue;
            }

            System.out.println("Computer Bowled: " + computerChoice);

            if (computerChoice == playerRun) {
                System.out.println("\nWicket !!! \n" + p1.name + " Total Score: " + p1.calcRuns(0));
                break;
            }

            System.out.println(p1.name + " Score: " + p1.calcRuns(playerRun));

            // Check if player has reached the target (only when chasing)
            if (isChasing && p1.totalRuns > computer.totalRuns) {
                System.out.println("\n" + p1.name + " reached the target!");
                break;
            }
        }
    }

    // isChasing = true means computer is batting second (chasing a target)
    void computerBatting(boolean isChasing) {
        System.out.println("\n--- Computer's Batting ---");
        while (true) {
            computerChoice = computerChoice();
            System.out.print("Pick Your Score (1-6): ");
            int playerRun = input.nextInt();
            if (playerRun < 1 || playerRun > 6) {
                System.out.println("Pick The Number Between 1 to 6");
                continue;
            }

            System.out.println("Computer Played: " + computerChoice);

            if (computerChoice == playerRun) {
                System.out.println("\nWicket !!! \nComputer Total Score: " + computer.calcRuns(0) + "\n");
                break;
            }

            System.out.println("Computer Score: " + computer.calcRuns(computerChoice));

            // Check if computer has reached the target (only when chasing)
            if (isChasing && computer.totalRuns > p1.totalRuns) {
                System.out.println("\nComputer reached the target!");
                break;
            }
        }
    }

    void displayResult() {
        System.out.println("\n===================== Match Result =====================\n");
        System.out.println(p1.name + " Score: " + p1.totalRuns);
        System.out.println("Computer Score: " + computer.totalRuns);
        if (computer.totalRuns > p1.totalRuns)
            System.out.println("Computer Wins! 🏆");
        else if (p1.totalRuns > computer.totalRuns)
            System.out.println(p1.name + " Wins! 🏆");
        else
            System.out.println("Match Tied! 🤝");
    }
}

class Cricket {
    String name;
    int totalRuns;

    Cricket() {
        this("Guest");
    }

    Cricket(String name) {
        this.name = name;
        totalRuns = 0;
    }

    int calcRuns(int runs) {
        totalRuns += runs;
        return totalRuns;
    }
}
