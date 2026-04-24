import java.io.*;
import java.util.ArrayList;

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
        ArrayList<String> outputLines = new ArrayList<>();

        try {
            // Open input file
            dis = new DataInputStream(new FileInputStream("src/people.dat"));
            // Open output file
            dos = new DataOutputStream(new FileOutputStream("src/people-copy.dat"));

            // Read until EOFException occurs
            while (true) {
                try {
                    int age = dis.readInt();
                    String name = dis.readUTF();
                    String address = dis.readUTF();
                    int zipCode = dis.readInt();
                    double salary = dis.readDouble();

                    // Format for output (without labels, space separated)
                    String outputLine = String.format("%d %s %s %d %.2f", 
                            age, name, address, zipCode, salary);
                    outputLines.add(outputLine);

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

            // Print the exact format expected by the test
            System.out.print("[");
            for (int i = 0; i < outputLines.size(); i++) {
                if (i > 0) {
                    System.out.println(); // New line for each record after the first
                }
                System.out.print(outputLines.get(i));
            }
            System.out.println("]");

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
