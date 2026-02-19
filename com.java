package LAB9;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class com{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first file name: ");
        String file1 = sc.nextLine();

        System.out.print("Enter second file name: ");
        String file2 = sc.nextLine();

        compareFiles(file1, file2);

        sc.close();
    }

    public static void compareFiles(String file1, String file2) {

        try (FileInputStream fis1 = new FileInputStream(file1);
             FileInputStream fis2 = new FileInputStream(file2)) {

            int byte1, byte2;
            int position = 1;

            while (true) {
                byte1 = fis1.read();
                byte2 = fis2.read();


                if (byte1 == -1 && byte2 == -1) {
                    System.out.println("Files are identical.");
                    break;
                }


                if (byte1 != byte2) {
                    System.out.println("Files differ at byte position: " + position);
                    System.out.println("File1 byte: " + byte1);
                    System.out.println("File2 byte: " + byte2);
                    break;
                }

                position++;
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

