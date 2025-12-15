package co.istad.generictype;

public class DemoGeneric<T,U> {
    private T data;
    private U secondaryData;

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setSecondaryData(U secondaryData) {
        this.secondaryData = secondaryData;
    }

    public U getSecondaryData() {
        return secondaryData;
    }
}
