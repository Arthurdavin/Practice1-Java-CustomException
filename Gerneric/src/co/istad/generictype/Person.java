package co.istad.generictype;

public class Person {
    private String name;
    private String gender;
    private Float height;

    public Person(String name, String gender, Float height) {
        this.name = name;
        this.gender = gender;
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public Float getHeight() {
        return height;
    }
}
