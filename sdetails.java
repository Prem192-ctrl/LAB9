package LAB9;

import java.io.*;
import java.util.Scanner;

public class sdetails {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter Student Roll No: ");
            int rollNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            // Step 2: Store data into file
            FileWriter fw = new FileWriter("students.txt", true);
            fw.write(rollNo + "," + name + "," + subject + "," + marks);
            fw.write("\n");
            fw.close();

            System.out.println("\nData successfully written to file.");

            // Step 3: Open file again and read contents
            System.out.println("\nReading data from file:\n");

            FileReader fr = new FileReader("students.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                System.out.println("Roll No: " + data[0]);
                System.out.println("Name: " + data[1]);
                System.out.println("Subject: " + data[2]);
                System.out.println("Marks: " + data[3]);
                System.out.println("---------------------------");
            }

            br.close();

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }

        sc.close();
    }
}

