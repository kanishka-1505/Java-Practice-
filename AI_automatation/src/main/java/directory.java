import java.io.*;
import java.nio.file.*;

public class directory {
///  1. CREATING THE DIRECTORY
    public static void main(String[] args) {
        Path directory = Paths.get("reports/2026-12-23");
        try {
            Files.createDirectories(directory);
            System.out.println("Directory created successfully!");
        } catch (IOException e) {
            System.out.println("Error creating directory: " + e.getMessage());///completed
        }
    }
}