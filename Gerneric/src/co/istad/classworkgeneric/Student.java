package co.istad.classworkgeneric;

public class Student extends Person{
    private float score;

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    public Student(String name, String gender, double height, float score) {
        super(name, gender, height);
        this.score = score;
    }
}
