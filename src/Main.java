import  java.util.Scanner ;
import java.util.Arrays;

public class Main {
    static Scanner scanner = new Scanner(System.in);


    static int gamesPlayed = 0;
    static int gamesWon = 0;
    static int gamesLost = 0;
    static int bestScore = 0;


    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            showMainMenu();

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    startGame();
                    break;
                case 2:
                    showRules() ;
                    break;
                case 3:
                    showStatistics() ;
                    break;
                case 0:
                    running = false;
                    System.out.println("GoodBye ");
                    break;

                default:
                    System.out.println("Invalid Number");
            }
            System.out.println();
        }
        scanner.close();
    }


    static void showMainMenu() {
        System.out.println("========================");
        System.out.println("*********** Number Guessing Game***********");
        System.out.println("========================");

        System.out.println("1 : Start New Game ");
        System.out.println("2 : Game Rules ");
        System.out.println("3 : Show Statistic ");
        System.out.println("0 : Exit ");


        System.out.println("Choose : ");
    }



    static void startGame() {
        System.out.println();
        System.out.println("********** New Game *********");

        String playerName = getPlayerName();

        int difficulty = chooseDifficulty();

        int maxNumber = getMaxNumber(difficulty);

        int maxAttempts = getMaxAttempts(difficulty);

        int secretNumber = generateNumber(maxNumber);

        int[] guesses = new int[maxAttempts];

        int result = playGame(secretNumber, maxNumber, maxAttempts, guesses);

        int attemptsUsed = getAttemptsUsed(guesses);

        int score = calculateScore(difficulty, attemptsUsed);

        if(result == 1) {
            gamesWon++;
            if(score > bestScore) {
                bestScore = score;
            }
            showResult(playerName, secretNumber, result, attemptsUsed, score, guesses);
        } else {
            gamesLost++;
            showResult(playerName, secretNumber, result, attemptsUsed, score, guesses);
        }
        gamesPlayed++;
    }



    static String getPlayerName() {

        scanner.nextLine();
        System.out.println("Enter Your Name : ");
        return scanner.nextLine();
    }


    static int chooseDifficulty() {

        System.out.println();
        System.out.println("Choose Difficulty : ");

        System.out.println("1. Easy");
        System.out.println("2. Medium");
        System.out.println("3. Hard");

        System.out.println("Choose : ");

        int difficulty = scanner.nextInt();

        while (difficulty < 1 || difficulty > 3) {
            System.out.println("Invalid Difficulty");
            System.out.println("Choose Again ");
            difficulty = scanner.nextInt();

        }
        return difficulty;
    }


    static int getMaxNumber(int difficulty) {

        if (difficulty == 1) {
            return 50;

        } else if (difficulty == 2) {
            return 100;
        } else {
            return 500;
        }
    }


    static int getMaxAttempts(int difficulty) {

        if (difficulty == 1) {
            return 10;

        } else if (difficulty == 2) {
            return 7;
        } else {
            return 5;
        }
    }


    static int generateNumber(int maxNumber) {

        return (int) (Math.random() * maxNumber) + 1;
    }


    static int playGame(int secretNumber, int maxNumber, int maxAttempts, int[] guesses) {

        System.out.println();

        System.out.println("Guess a number between 1 and " + maxNumber);

        for (int i = 0; i < maxAttempts; i++) {
            System.out.println();
            System.out.println(
                    "Attempt " + (i + 1) + " / " + maxAttempts
            );

            System.out.println("Your Guess ");
            int guess = scanner.nextInt();

            while (guess < 1 || guess > maxNumber) {
                System.out.println("Number must be between 1 and" + maxNumber);
                System.out.println("Enter Again : ");
                guess = scanner.nextInt();
            }

            guesses[i] = guess;

            int result = checkGuess(
                    secretNumber, guess
            );

            if (result == -1) {
                System.out.println("Too Low !");
            } else if (result == 1) {
                System.out.println("Too High !");
            } else {
                System.out.println();
                System.out.println("Correct !");
                System.out.println("You Guessed the number !");
                return 1;
            }
        }
        System.out.println("Game over :(");
        return 0;
    }


    static int checkGuess(int secretNumber, int guess) {

        if (guess < secretNumber) {
            return -1;
        } else if (guess > secretNumber) {
            return 1;
        } else {
            return 0;
        }
    }


    static int getAttemptsUsed(int[] guesses) {

        int count = 0;
        for (int i = 0; i < guesses.length; i++) {
            if (guesses[i] != 0) {
                count++;
            }
        }
        return count;
    }

    static int calculateScore(int difficulty, int attemptsUsed) {

        int baseScore = 0;
        if (difficulty == 1) {
            baseScore = 100;
        } else if (difficulty == 2) {
            baseScore = 200;
        } else {
            baseScore = 500;
        }

        int score = baseScore - ((attemptsUsed - 1) * 20);
        if(score < 10) {
            score = 10;
        }
        return score;
    }


    static void showResult(String getPlayerName, int secretNumber, int result, int attemptsUsed, int score, int[] guesses) {
        System.out.println();
        System.out.println("******Result******");
        System.out.println("Player: " + getPlayerName);
        System.out.println("Secret number: " + secretNumber);
        System.out.println("Attempts used: " + attemptsUsed);
        System.out.println("Score: " + score);
        guesses = Arrays.copyOf(guesses, attemptsUsed);
        System.out.println("Guess history: " + Arrays.toString(guesses));
    }


    static void showRules() {
        System.out.println("Rules: " + "\n" + "Minimum number to be chosen is 1." + "\n" + "Once attempts have been used up, you have to restart the game.");
    }

    static void showStatistics() {
        System.out.println("******Statistics******");
        System.out.println("Games Played: " + gamesPlayed);
        System.out.println("Games Won: " + gamesWon);
        System.out.println("Games Lost: " + gamesLost);
        System.out.println("Best score: " + bestScore);

    }
}