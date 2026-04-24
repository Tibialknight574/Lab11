import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

/**
 * File: Person.java
 * Class: CSCI 1302
 * Author: Noel Marcus
 * Created on: Apr 24, 2026
 * Last Modified: Apr 24, 2026
 * Description: Person class with age, name, address, zip code, and salary.
 *              Implements Serializable and Comparable for object serialization
 *              and sorting by salary in descending order.
 */
public class Person implements Serializable, Comparable<Person> {
    private static final long serialVersionUID = 1L;

    private int age;
    private String name;
    private String address;
    private int zipCode;
    private double salary;

    // Default constructor
    public Person() {
        this.age = 0;
        this.name = "";
        this.address = "";
        this.zipCode = 0;
        this.salary = 0.0;
    }

    // Parameterized constructor
    public Person(int age, String name, String address, int zipCode, double salary) {
        this.age = age;
        this.name = name;
        this.address = address;
        this.zipCode = zipCode;
        this.salary = salary;
    }

    // Accessors (getters)
    public int getAge() { return age; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public int getZipCode() { return zipCode; }
    public double getSalary() { return salary; }

    // Mutators (setters)
    public void setAge(int age) { this.age = age; }
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setZipCode(int zipCode) { this.zipCode = zipCode; }
    public void setSalary(double salary) { this.salary = salary; }

    // toString method with formatted currency
    @Override
    public String toString() {
        return String.format("Age: %d, Name: %s, Address: %s, Zip: %d, Salary: $%,.2f",
                age, name, address, zipCode, salary);
    }

    // Compare by salary in descending order
    @Override
    public int compareTo(Person other) {
        return Double.compare(other.salary, this.salary); // descending
    }
}
