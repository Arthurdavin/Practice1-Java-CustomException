package co.istad.generictype;

public class BoxMain {
    public static void main(String[] args) {
        DemoGeneric<String ,Double> box = new DemoGeneric<>();
        box.setData("404");
        box.setSecondaryData(3.14);
        System.out.println(box.getData());
        System.out.println(box.getSecondaryData());
    }
}
