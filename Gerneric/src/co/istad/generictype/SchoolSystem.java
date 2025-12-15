package co.istad.generictype;

import java.math.BigDecimal;

public class SchoolSystem {

    public static void main(String[] args) {

        School<Person> school = new School<>();

        // Add Student
        school.add(new Student("Dara", "Male", 1.70F, 99.99));

        // Add Teacher
        school.add(new Teacher("Vin", "Male", 1.65F, BigDecimal.valueOf(1000)));

        // Display all
        school.getData().forEach(person -> {

            System.out.println("Name   : " + person.getName());
            System.out.println("Gender : " + person.getGender());
            System.out.println("Height : " + person.getHeight());

            if (person instanceof Student s) {
                System.out.println("Score  : " + s.getScore());
            } else if (person instanceof Teacher t) {
                System.out.println("Salary : " + t.getSalary());
            }

            System.out.println("-----------------------------");
        });
    }
}
