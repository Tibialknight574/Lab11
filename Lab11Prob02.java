import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

/**
 * File: Lab11Prob02.java
 * Class: CSCI 1302
 * Author: Noel Marcus
 * Created on: Apr 24, 2026
 * Last Modified: Apr 24, 2026
 * Description: Read people.dat into Person objects, sort by salary
 *              (descending), and write sorted data to people-salary-sorted.dat.
 */
public class Lab11Prob02 {
    public static void main(String[] args) {
        DataInputStream dis = null;
        BufferedWriter bw = null;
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

            // Write sorted data to output file
            bw = new BufferedWriter(new FileWriter("src/people-salary-sorted.dat"));
            for (Person p : people) {
                bw.write(p.toString());
                bw.newLine();
            }

            System.out.println("Data sorted by salary (descending) and written to people-salary-sorted.dat");
            System.out.println("=".repeat(70));
            System.out.println("Sorted data:");
            for (Person p : people) {
                System.out.println(p);
            }

        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (dis != null) dis.close();
                if (bw != null) bw.close();
            } catch (IOException e) {
                System.err.println("Error closing files: " + e.getMessage());
            }
        }
    }
}
