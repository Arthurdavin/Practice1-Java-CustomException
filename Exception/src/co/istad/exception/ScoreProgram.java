package co.istad.exception;

import java.util.Scanner;

public class ScoreProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            try {
                System.out.print("Enter score: ");
                double score = Double.parseDouble(scanner.nextLine());
                validateScore(score);
                System.out.println("Result: "+ score);
            }catch (ScoreFormatException_custom e){
                System.out.println("Score_Format: "+e.getMessage());
            }
            catch (NumberFormatException e) {
                System.out.println("NUM_FORMAT:" + e.getMessage());
            }
//            catch (InputMismatchException e){
//                System.out.println("Input Number");
//                scanner.next();
//            }
        }while (true);
    }
    private static void validateScore(double score)
            throws ScoreFormatException_custom{
        if(score<0||score>100){
            throw new  ScoreFormatException_custom("Score invalid...");
        }
    }
}
