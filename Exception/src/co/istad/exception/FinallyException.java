package co.istad.exception;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FinallyException {
    public static void main(String[] args) {
        BufferedReader bf = null;

        try {
            bf = new BufferedReader(new FileReader("src/co/istad/exception/person.txt"));
            System.out.println("File opened successfully");

        } catch (FileNotFoundException ex) {
            System.out.println("File not found!");

        } finally {
            if (bf != null) {
                try {
                    bf.close();
                    System.out.println("File closed");
                } catch (IOException e) {
                    System.out.println("Error closing file");
                }
            }
        }
    }
}
