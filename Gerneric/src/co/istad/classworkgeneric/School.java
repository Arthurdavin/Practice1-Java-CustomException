package co.istad.classworkgeneric;

import java.util.ArrayList;
import java.util.List;

public class School<T extends Person> {
    private List<T> data = new ArrayList<>();

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }
    public void add(T person){
        data.add(person);
    }
}
