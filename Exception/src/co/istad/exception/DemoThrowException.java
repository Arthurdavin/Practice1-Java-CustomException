package co.istad.exception;

public class DemoThrowException {


    public static void main(String[] args) {
        try{
            double result = divide(9,0);
            System.out.println("ResultL: "+ result);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try{
            double result = divide2(9,0);
            System.out.println("ResultL: "+ result);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }


    private static double divide(int x, int y){
        if(y==0)
            throw new IllegalArgumentException("Divide by zero is not allowed");
        return (double) x /y;
    }


    private static double divide2(int x, int y) throws Exception{
        if(y==0)
            throw new Exception("Divide by zero is not allowed");
        return (double) x /y;
    }

}
