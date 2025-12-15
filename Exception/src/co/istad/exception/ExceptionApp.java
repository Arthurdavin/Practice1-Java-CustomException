package co.istad.exception;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class ExceptionApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try{
            System.out.print("Enter Menu Option: ");
            int op = Integer.parseInt(scanner.nextLine());
            Path path ;

            switch (op){
                case 1-> path = Paths.get("src/co/istad/exception/data.txt");
                case 2-> path = Paths.get("src/co/istad/exception/data2.txt");
                default -> throw new IllegalStateException("Invalid menu option");
            }

            String data = Files.readString(path);
            System.out.println("Data is "+ data);
        }

        catch (IOException | NumberFormatException | IllegalStateException e){
            System.out.println(e.getClass().getSimpleName()+" : "+ e.getMessage());
        }

//        catch (IOException e){
//            System.out.println("Invalid IOException: "+ e.getMessage());
//        }catch (NumberFormatException e){
//            System.out.println("Invalid NumberFormatException: "+ e.getMessage());
//        }catch (IllegalStateException e){
//            System.out.println("Invalid IllegalStateException: "+ e.getMessage());
//        }

        finally {
            System.out.println("Where have you been.....");
        }

    }
}
