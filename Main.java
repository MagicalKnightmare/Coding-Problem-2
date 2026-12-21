import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;
public class Main {
    // Length of the lists I'm working with
    private static final int LIST_LENGTH = 60;
    public static void main(String[] args) {
        // Set up a file for input, current test 
        File f = new File("masterList.txt");
        
        String[] masterList = new String[LIST_LENGTH];

        // Read in the list of all Strategems
        masterList = readMaster(f, masterList);

        // Make and randomize some "player" priority lists for testing
        int[][] prioLists = randomizePrioLists(LIST_LENGTH);
        int[] prioList1 = prioLists[0];
        int[] prioList2 = prioLists[1];
        int[] prioList3 = prioLists[2];
        int[] prioList4 = prioLists[3];

        System.out.println(prioList1[0]);
        System.out.println(prioList1[1]);
        

        // I'm going to need command line args, I think
    }

    /*
    The method to read in the master list of Strategems from a fixed file
    */
    private static String[] readMaster(File f, String[] arr) {
        // Read in a line at a time, until EOF, scanner auto-closes
        try (Scanner scanIn = new Scanner(f)) {
            int i = 0;
            while(scanIn.hasNextLine()) {
                String next = scanIn.nextLine();
                arr[i] = next;
                i++;
            }
            return arr;
        // Ideally I never try and hand it an improper file
        } catch (FileNotFoundException e) {
            System.out.print("File not found, fix your code. L");
            return null;
        }
    }

    /*
    Quick method to get a set of four random order int arrays of the specified length
    */
    private static int[][] randomizePrioLists(int length) {
        int[] prioList1 = getRandomArray(length);
        int[] prioList2 = getRandomArray(length);
        int[] prioList3 = getRandomArray(length);
        int[] prioList4 = getRandomArray(length);
        int[][] result =  {prioList1, prioList2, prioList3, prioList4};
        return result;
    }

    /*
    A method to make arrays of randomly shuffled integers # 0 to # length
    */
    private static int[] getRandomArray(int length) {
        // Make an array that's elements are their indexes
        int[] result = new int[length];
        for (int i = 0; i < length; i++) {
            result[i] = i;
        }

        // A common Fisher-Yates shuffle implementation
        // Iterate backwards through the list, swapping a random element
        // from the unvisited portion of the list into the current index
        Random rand = new Random();
        for (int i = result.length - 1; i > 0; i--) {
            // random number from 0 to len, then 0 to len-1 ...
            int index = rand.nextInt(i + 1);
            // swap
            int temp = result[index];
            result[index] = result[i];
            result[i] = temp;
        }

        return result;
    }

}