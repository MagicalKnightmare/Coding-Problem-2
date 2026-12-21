import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Set up a file for input, current test 
        File f = new File("input.txt");
        try (Scanner scanIn = new Scanner(f)) {
            while(scanIn.hasNextLine()) {
                String priorities = scanIn.nextLine();
                System.out.println(priorities);
            }
        } catch (FileNotFoundException e) {
            System.out.print("File not found, fix your code. L");
        }

        IO.readln();
    }
}