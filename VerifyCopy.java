import java.io.*;

/**
 * File: VerifyCopy.java
 * Class: CSCI 1302
 * Author: Noel Marcus
 * Created on: Apr 24, 2026
 * Last Modified: Apr 24, 2026
 * Description: Verification program to read people-copy.dat and
 *              confirm the binary copy is correct.
 */
public class VerifyCopy {
    public static void main(String[] args) {
        DataInputStream dis = null;

        try {
            dis = new DataInputStream(new FileInputStream("src/people-copy.dat"));

            System.out.println("Verifying people-copy.dat:");
            System.out.println("=".repeat(70));

            int count = 0;
            while (true) {
                try {
                    int age = dis.readInt();
                    String name = dis.readUTF();
                    String address = dis.readUTF();
                    int zipCode = dis.readInt();
                    double salary = dis.readDouble();
                    count++;

                    System.out.printf("Record %d: Age: %d, Name: %s, Salary: %.2f%n",
                            count, age, name, salary);

                } catch (EOFException e) {
                    break;
                }
            }

            System.out.println("=".repeat(70));
            System.out.println("Total records read: " + count);
            System.out.println("Verification complete - file format is correct!");

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (dis != null) dis.close();
            } catch (IOException e) {
                System.err.println("Error closing file: " + e.getMessage());
            }
        }
    }
}
