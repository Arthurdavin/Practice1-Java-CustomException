package co.istad.generictype;

import java.util.List;

public class BoundedType {
    public static void printNumbers(List<? extends Number> list) {
        for (Number n : list) {
            System.out.println(n);
        }
    }

    public static void printList(List<?> list) {
        for (Object o : list) {
            System.out.println(o);
        }
    }

    public static double total(List<? extends Number> numbers) {
        double sum = 0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }

    public static void main(String[] args) {
        printNumbers(List.of(1, 23, 14));
        printNumbers(List.of(1.2, 2.5, 1.4));

        printList(List.of("Hello", "World"));
    }
}
