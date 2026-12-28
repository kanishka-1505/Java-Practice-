import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class day5{    ///older version of api connection
    public void StudentFile() {
        String outputFile = "data/report.txt";
        String story = "This is Story";

        File directory = new File("data");
        directory.mkdirs();

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(story);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Story file created successfully");
    }

    public void Nio() {     ///new version of api connection
            try {
                Path path = Paths.get("Test.txt");
                Files.writeString(path, "This is text");
                String data = Files.readString(path);
                System.out.println(data);

            } catch (Exception e) {
                e.printStackTrace();
            }

    }
    public  static void main(String[] args) {
        day5 obj = new day5();
        obj.StudentFile();
        obj.Nio();
    }
}
