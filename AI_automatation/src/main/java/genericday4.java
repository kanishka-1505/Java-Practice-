//import java.io.File;
//import java.io.FileWriter;
//import java.util.HashMap;
//import java.util.Map;
//
//public class genericday4 {
//    public static void main(String[] args) {
//
//        String abc = "THIS IS TEXT ";
//        File f = new File("file/Abc.txt");
//        File file = new File("xyz.txt");
//        System.out.println(f);
//        System.out.println(f.exists());
//        System.out.println(f.getName());
//        System.out.println(file.getName());
//    }
//}



import java.io.*;
import java.util.*;
public class genericday4 {
    public static void main(String[] args) {
        // 1. Create HashMap
        HashMap<String, Integer> map = new HashMap<>();
        try {
            // 2. Read file
            BufferedReader br = new BufferedReader(
                    new FileReader("data/story.txt")
            );
            String line;
            while ((line = br.readLine()) != null) {
                // 3. Convert into lowercase
                line = line.toLowerCase();
                // 4. Split words
                String[] words = line.split(" ");
                // 5. Count words
                for (String word : words) {
                    word = word.replaceAll("[^a-z]", "");
                    if (!word.isEmpty()) {
                        map.put(word,
                                map.getOrDefault(word, 0) + 1);
                    }
                }
            }
            br.close();
            // 6. Print words in A-Z order
            System.out.println("Words in A-Z order:");
            TreeMap<String, Integer> tree =
                    new TreeMap<>(map);
            for (String word : tree.keySet()) {
                System.out.println(word + " = " + tree.get(word));
            }
            // 7. Sort by frequency
            ArrayList<String> list =
                    new ArrayList<>(map.keySet());
            Collections.sort(list, (a, b) ->
                    map.get(b) - map.get(a));
            System.out.println("\nTop 5 words:");

            for (int i = 0; i < Math.min(5, list.size()); i++) {
                String word = list.get(i);
                System.out.println(
                        word + " = " + map.get(word)
                );
            }

            // 8. Write result in report.txt
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("data/report.txt")
            );
            bw.write("Word Frequency Report");
            bw.newLine();
            for (String word : tree.keySet()) {
                bw.write(word + " = " + tree.get(word));
                bw.newLine();
            }
            bw.write("\nTop 5 Words:");
            bw.newLine();
            for (int i = 0; i < Math.min(5, list.size()); i++) {
                String word = list.get(i);

                bw.write(word + " = " + map.get(word));
                bw.newLine();
            }

            bw.close();
            System.out.println("\nReport created successfully!");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
