import java.io.*;

/**
 * File: Lab11Prob01.java
 * Class: CSCI 1302
 * Author: Noel Marcus
 * Created on: Apr 24, 2026
 * Last Modified: Apr 24, 2026
 * Description: Read binary data from people.dat, display to console,
 *              and write an exact copy to people-copy.dat.
 */
public class Lab11Prob01 {
    public static void main(String[] args) {
        DataInputStream dis = null;
        DataOutputStream dos = null;

        try {
            // Open input file
            dis = new DataInputStream(new FileInputStream("src/people.dat"));
            // Open output file
            dos = new DataOutputStream(new FileOutputStream("src/people-copy.dat"));

            System.out.println("Reading data from people.dat:");
            System.out.println("=".repeat(70));

            // Read until EOFException occurs
            while (true) {
                try {
                    int age = dis.readInt();
                    String name = dis.readUTF();
                    String address = dis.readUTF();
                    int zipCode = dis.readInt();
                    double salary = dis.readDouble();

                    // Display to console
                    System.out.printf("Age: %d, Name: %s, Address: %s, Zip: %d, Salary: %.2f%n",
                            age, name, address, zipCode, salary);

                    // Write exact copy to output file
                    dos.writeInt(age);
                    dos.writeUTF(name);
                    dos.writeUTF(address);
                    dos.writeInt(zipCode);
                    dos.writeDouble(salary);

                } catch (EOFException e) {
                    // End of file reached
                    break;
                }
            }

            System.out.println("=".repeat(70));
            System.out.println("Data successfully copied to people-copy.dat");

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Close resources
            try {
                if (dis != null) dis.close();
                if (dos != null) dos.close();
            } catch (IOException e) {
                System.err.println("Error closing files: " + e.getMessage());
            }
        }
    }
}
