package co.istad.generictype;

import java.util.ArrayList;
import java.util.List;


public class ReviewCollection {
    public static void main(String[] args) {
//        List<String> list = new ArrayList<>();
//        list.add("chhay davin");
//        list.add("long sotheara");
//        list.add("por thai hout");
//        System.out.println(list);

        List<Object> list = new ArrayList<>();
        list.add(12.4);
        list.add("Hello");
        Double sum = (double) list.getFirst()+10;
        System.out.println(sum);
    }
}
