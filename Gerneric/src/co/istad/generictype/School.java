package co.istad.generictype;

import java.util.ArrayList;
import java.util.List;

public class School<T extends Person> {

    private List<T> data = new ArrayList<>();

    public List<T> getData() {
        return data;
    }

    public void add(T person) {
        data.add(person);
    }
}
