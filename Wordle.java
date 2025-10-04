import java.util.Scanner;

public class Wordle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Wordle!");
        gameLoop(scanner);
        scanner.close();
    }

    public static void gameLoop(Scanner scan){
        WordBank wordBank = new WordBank();
        String secretWord = wordBank.getRandomWord();
        char[] targetCharacters = secretWord.toCharArray();
        System.out.println("A secret word has been chosen. Try to guess it!");
        int attempts = 5;
        while(attempts > 0){
            System.out.println(attempts +" attempts remaining");
            String guess = scan.nextLine().trim().toLowerCase();
            while(guess.length() != 5){
                System.out.println("5 Letter words!" + "\n" + "Try again:");
                guess = scan.nextLine().trim().toLowerCase();
            }
            char[] guessCharacters = guess.toCharArray();
            char[] feedback = new char[5];
            for(int i = 0; i < 5; ++i){
                if(guessCharacters[i] == targetCharacters[i]){
                    feedback[i] = '+'; // Green
                } else if(secretWord.indexOf(guessCharacters[i]) != -1){
                    feedback[i] = '!'; // Yellow
                } else {
                    feedback[i] = 'X'; // Black
                }
            }
            System.out.println(new String(feedback));

            if(guess.equals(secretWord)){
                System.out.println("Congratulations! You've guessed the word: " + secretWord);
                System.out.println("You had " + attempts + " attempts remaining.");
                break;
            }
            attempts--;
            
        }
        
        System.out.println("The secret word was: " + secretWord);
        
    }
    
}
