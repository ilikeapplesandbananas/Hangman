import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        
        // Java Hangman Game

        String filePath = "src/words.txt"; // Path to the file containing words
        ArrayList<String> words = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new java.io.FileReader(filePath))) {
            String line;
            while((line = reader.readLine()) != null) {
                words.add(line.trim());
            }
        } 
        catch(FileNotFoundException e) {
            System.out.println("Word file not found. Please ensure 'words.txt' is in the correct location.");
        } 
        catch(IOException e) {
            System.out.println("Error reading word file.");
        }

        Random random = new Random();

        String word = words.get(random.nextInt(words.size())); // Randomly select a word from the list


        try(Scanner scanner = new Scanner(System.in)) {
            ArrayList<Character> wordState = new ArrayList<>();
            int wrongGuesses = 0;

            for(int i = 0; i < word.length(); i++) {
                wordState.add('_');
            }
            
            System.out.println("************************");
            System.out.println("Welcome to the Java Hangman!");
            System.out.println("************************");
        
            while(wrongGuesses < 6) {
                
                System.out.println(getHangmanArt(wrongGuesses));


                System.out.println("Word: ");

            for(char c : wordState) {
                System.out.print(c + " ");
            }
            System.out.println("\n");

            System.out.print("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            if(word.indexOf(guess) >= 0) {
                System.out.println("Correct guess!");

                for(int i = 0; i < word.length(); i++) {
                    if(word.charAt(i) == guess) {
                        wordState.set(i, guess);
                    }
                }

                if(!wordState.contains('_')) {
                    System.out.println(getHangmanArt(wrongGuesses));
                    System.out.println("Congratulations! You've guessed the word: " + word);
                    break; // Player has guessed the word
                }

            } else {
                wrongGuesses++;
                System.out.println("Wrong guess!");
                
            }
            }

            if(wrongGuesses >= 6) {
                System.out.println(getHangmanArt(wrongGuesses));
                System.out.println("Game Over! The word was: " + word);
            }
        }

        
}
    static String getHangmanArt(int wrongGuesses) {
       
        return switch (wrongGuesses) {
            case 0 -> """
                +----+
                |   |
                    |
                    |
                    |
                    |
                =========
                """;
            case 1 -> """
                +----+
                |   |
                O   |
                    |
                    |
                    |
                =========
                """;
            case 2 -> """
                +----+
                |   |
                O   |
                |   |
                    |
                    |
                =========
                """;
            case 3 -> """
                +----+
                |   |
                O   |
               /|   |
                    |
                    |
                =========
                """;
            case 4 -> """
                +----+
                |   |
                O   |
               /|\\  |
                    |
                    |
                =========
                """;
            case 5 -> """
                +----+
                |   |
                O   |
               /|\\  |
               /    |
                    |
                =========
                """;
            case 6 -> """
                +----+
                |   |
                O   |
               /|\\  |
               / \\  |
                    |
                =========
                """;
            default -> "";
        };
    }
}

