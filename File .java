
import java.io.*;
import java.util.*;

public class WordFrequency {
    public static void main(String[] args) {

        try {
            // Read input file
            FileReader fr = new FileReader("input.txt");
            BufferedReader br = new BufferedReader(fr);

            HashMap<String, Integer> words = new HashMap<>();

            String line;

            while ((line = br.readLine()) != null) {

                String[] arr = line.toLowerCase().split("\\s+");

                for (String word : arr) {
                    if (!word.isEmpty()) {
                        words.put(word, words.getOrDefault(word, 0) + 1);
                    }
                }
            }

            br.close();

            // Write output file
            FileWriter fw = new FileWriter("output.txt");

            for (String word : words.keySet()) {
                fw.write(word + " : " + words.get(word) + "\n");
            }

            fw.close();

            System.out.println("Word frequency saved successfully.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
