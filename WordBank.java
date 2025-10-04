import java.util.ArrayList;
import java.util.Random;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class WordBank extends ArrayList<String> {
    public WordBank() {
        super();
        try (BufferedReader br = new BufferedReader(new FileReader("words.txt"))) {
            String line = br.readLine(); // read the single line
            if (line != null) {
                String[] words = line.split(","); // split on commas
                for (String word : words) {
                    word = word.trim(); // remove whitespace
                    if (!word.isEmpty()) {
                        this.add(word);
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getRandomWord() {
        Random rand = new Random();
        return this.get(rand.nextInt(this.size()));
    }
}
