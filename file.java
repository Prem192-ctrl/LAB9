package LAB9;

import java.io.*;
import java.util.Scanner;

public class file {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter source file name: ");
        String sourceFile = sc.nextLine();

        System.out.print("Enter destination file name: ");
        String destinationFile = sc.nextLine();

        System.out.println("Choose Copy Method:");
        System.out.println("1. Character Stream (FileReader & FileWriter)");
        System.out.println("2. Byte Stream (FileInputStream & FileOutputStream)");
        System.out.print("Enter your choice (1 or 2): ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                copyUsingCharacterStream(sourceFile, destinationFile);
                break;
            case 2:
                copyUsingByteStream(sourceFile, destinationFile);
                break;
            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }


    public static void copyUsingCharacterStream(String source, String destination) {
        try (FileReader fr = new FileReader(source);
             FileWriter fw = new FileWriter(destination)) {

            int ch;
            while ((ch = fr.read()) != -1) {
                fw.write(ch);
            }

            System.out.println("File copied successfully using Character Stream!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    public static void copyUsingByteStream(String source, String destination) {
        try (FileInputStream fis = new FileInputStream(source);
             FileOutputStream fos = new FileOutputStream(destination)) {

            int data;
            while ((data = fis.read()) != -1) {
                fos.write(data);
            }

            System.out.println("File copied successfully using Byte Stream!");

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

