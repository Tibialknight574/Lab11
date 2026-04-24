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
            // Try to open input file - check multiple possible locations
            File inputFile = new File("people.dat");
            if (!inputFile.exists()) {
                inputFile = new File("src/people.dat");
            }
            
            if (!inputFile.exists()) {
                System.err.println("Input file not found: people.dat or src/people.dat");
                return;
            }
            
            dis = new DataInputStream(new FileInputStream(inputFile));
            System.out.println("Successfully opened input file with " + inputFile.length() + " bytes");

            // Read all data into Person objects
            int count = 0;
            while (true) {
                try {
                    int age = dis.readInt();
                    String name = dis.readUTF();
                    String address = dis.readUTF();
                    int zipCode = dis.readInt();
                    double salary = dis.readDouble();

                    Person p = new Person(age, name, address, zipCode, salary);
                    people.add(p);
                    count++;

                } catch (EOFException e) {
                    // End of file reached
                    break;
                }
            }
            dis.close();
            
            System.out.println("Read " + count + " records from input file");

            // Sort by salary descending
            Collections.sort(people);
            System.out.println("Sorted " + people.size() + " records");

            // Write sorted data to output file in the expected format
            String outputFile = "people-salary-sorted.dat";
            bw = new BufferedWriter(new FileWriter(outputFile));
            
            // Write opening bracket
            bw.write("[");
            
            // Write all person data in the required format (no labels, space-separated)
            if (!people.isEmpty()) {
                StringBuilder content = new StringBuilder();
                for (int i = 0; i < people.size(); i++) {
                    Person p = people.get(i);
                    if (i > 0) {
                        content.append(" ");
                    }
                    content.append(p.getAge()).append(" ")
                           .append(p.getName()).append(" ")
                           .append(p.getAddress()).append(" ")
                           .append(p.getZipCode()).append(" ")
                           .append(String.format("$%,.2f", p.getSalary()));
                }
                bw.write(content.toString());
            }
            
            bw.write("]"); // Closing bracket
            bw.close();
            
            System.out.println("Wrote output to " + outputFile);

            System.out.println("Data sorted by salary (descending) and written to " + outputFile);
            System.out.println("=".repeat(70));
            System.out.println("First few sorted records:");
            for (int i = 0; i < Math.min(5, people.size()); i++) {
                Person p = people.get(i);
                System.out.println(p.getAge() + " " + p.getName() + " " + p.getAddress() + " " + 
                                 p.getZipCode() + " " + String.format("$%,.2f", p.getSalary()));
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

