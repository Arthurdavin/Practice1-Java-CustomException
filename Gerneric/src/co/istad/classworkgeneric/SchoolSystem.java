package co.istad.classworkgeneric;

import java.math.BigDecimal;

public class SchoolSystem {
    public static void main(String[] args) {
        School<Person> school = new School<>();
//       lower bounded 
        school.add(new Student("Davin","male",1.74,99));
        school.add(new Teacher("Arthur Davin","male",1.78,BigDecimal.valueOf(10000)));
        school.getData().forEach(person->{
            System.out.println("Name: "+ person.getName());
            System.out.println("Gender: "+ person.getGender());
            System.out.println("Height: "+ person.getHeight());
            if (person instanceof Student s){
                System.out.println("Score: "+ s.getScore());
            } else if (person instanceof Teacher t) {
                System.out.println("Salary: "+ t.getSalary());
            }
            else {
                System.out.println("Invalid information...!");
            }
        });

    }
}
