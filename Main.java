import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Set up a file for input, current test 
        File f = new File("masterList.txt");
        String[] masterList = new String[60];

        // Read in a line at a time, until EOF
        try (Scanner scanIn = new Scanner(f)) {
            int i = 0;
            while(scanIn.hasNextLine()) {
                String next = scanIn.nextLine();
                masterList[i] = next;
                i++;
            }

        // Ideally I never try and hand it an improper file
        } catch (FileNotFoundException e) {
            System.out.print("File not found, fix your code. L");
        }

        System.out.println(masterList[59]);

        // I'm going to need command line args, I think
    }
}