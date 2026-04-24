import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

/**
 * File: Lab11Prob03.java
 * Class: CSCI 1302
 * Author: Noel Marcus
 * Created on: Apr 24, 2026
 * Last Modified: Apr 24, 2026
 * Description: Read people.dat into Person objects, sort by salary
 *              (descending), and write serialized Person objects to
 *              people-salary-sorted-objects.dat.
 */
public class Lab11Prob03 {
    public static void main(String[] args) {
        DataInputStream dis = null;
        ObjectOutputStream oos = null;
        ArrayList<Person> people = new ArrayList<>();

        try {
            // Open input file
            dis = new DataInputStream(new FileInputStream("src/people.dat"));

            // Read all data into Person objects
            while (true) {
                try {
                    int age = dis.readInt();
                    String name = dis.readUTF();
                    String address = dis.readUTF();
                    int zipCode = dis.readInt();
                    double salary = dis.readDouble();

                    Person p = new Person(age, name, address, zipCode, salary);
                    people.add(p);

                } catch (EOFException e) {
                    // End of file reached
                    break;
                }
            }
            dis.close();

            // Sort by salary descending
            Collections.sort(people);

            // Write serialized Person objects to output file
            oos = new ObjectOutputStream(new FileOutputStream("src/people-salary-sorted-objects.dat"));
            for (Person p : people) {
                oos.writeObject(p);
            }

            System.out.println("Serialized Person objects written to people-salary-sorted-objects.dat");
            System.out.println("=".repeat(70));
            System.out.println("Sorted data (from objects):");
            for (Person p : people) {
                System.out.println(p);
            }

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (dis != null) dis.close();
                if (oos != null) oos.close();
            } catch (IOException e) {
                System.err.println("Error closing files: " + e.getMessage());
            }
        }
    }
}
