package Task_1;

import java.io.*;
import java.util.Scanner;

public class FileHandlingUtility {

    static String fileName = "sample.txt";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n---- FILE HANDLING UTILITY ----");
            System.out.println("1. Write to File");
            System.out.println("2. Read File");
            System.out.println("3. Modify File");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    writeFile(sc);
                    break;
                case 2:
                    readFile();
                    break;
                case 3:
                    modifyFile(sc);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }

    // Write File
    public static void writeFile(Scanner sc) {
        try {
            FileWriter writer = new FileWriter(fileName);
            System.out.print("Enter text to write: ");
            String text = sc.nextLine();
            writer.write(text);
            writer.close();
            System.out.println("File written successfully!");
        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    // Read File
    public static void readFile() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            String line;
            System.out.println("\nFile Content:");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // Modify File
    public static void modifyFile(Scanner sc) {
        try {
            System.out.print("Enter new content to replace old content: ");
            String newText = sc.nextLine();

            FileWriter writer = new FileWriter(fileName);
            writer.write(newText);
            writer.close();

            System.out.println("File modified successfully!");
        } catch (IOException e) {
            System.out.println("Error modifying file.");
        }
    }
}
