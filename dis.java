package LAB9;

import java.io.*;
import java.util.Scanner;

public class dis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the file name: ");
        String fileName = sc.nextLine();

        int characters = 0;
        int words = 0;
        int lines = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {
                lines++;

                // Count characters (including spaces, excluding newline)
                characters += line.length();

                // Count words
                String[] wordArray = line.trim().split("\\s+");
                if (!line.trim().isEmpty()) {
                    words += wordArray.length;
                }
            }

            System.out.println("\nFile Statistics:");
            System.out.println("Number of Lines      : " + lines);
            System.out.println("Number of Words      : " + words);
            System.out.println("Number of Characters : " + characters);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
