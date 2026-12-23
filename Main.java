import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;
public class Main {
    // Length of the lists I'm working with
    private static final int LIST_LENGTH = 94;
    public static void main(String[] args) {
        // Set up a file for input, current test 
        File f = new File("masterList.csv");
        
        // Initalize a list to manufacture objects into
        Stratagem[] masterList = new Stratagem[LIST_LENGTH];

        // Read the CSV and manufacture the objects
        masterList = readMaster(f, masterList);

        boolean responseBad = true;
        while(responseBad) {
            // Select between the random data and the real data
            String programMode = IO.readln("Select mode: Random, or Player Submitted:\n");
            String algorithmSetting = IO.readln("I for independent loadouts, D for dependent:\n");

            switch (programMode) {
                case "Random" -> {
                    responseBad = false;
                    // Make and randomize some "player" priority lists, to use as input data
                    int[][] prioLists = randomizePrioLists(LIST_LENGTH);
                    int[] chosen = new int[16];

                    // Run algo
                    loadoutSelect(algorithmSetting, chosen, prioLists, masterList);

                    // Print results
                    printLoadout(masterList, chosen);
                }
                case "Player Submitted" -> {
                    responseBad = false;
                    int[] chosen = new int[16];

                    // Read in player lists
                    File playerListsFile = new File("realData.csv");
                    int[][] playerLists = readPlayerLists(playerListsFile);

                    // Run algo
                    loadoutSelect(algorithmSetting, chosen, playerLists, masterList);

                    // Print results
                    printLoadout(masterList, chosen);
                }
                default -> {
                    System.out.println("Spell correctly.");

                }
            }
        }

    }

    /*
    The method to read in the master list of Stratagems from a fixed file
    */
    private static Stratagem[] readMaster(File f, Stratagem[] arr) {
        // Read in a line at a time, until EOF, scanner auto-closes
        try (Scanner scanIn = new Scanner(f)) {
            int i = -1;
            // Split the CSV on commas
            String regex = "[,]";
            while(scanIn.hasNextLine()) {
                String next = scanIn.nextLine();
                // Skip line one
                if(i >= 0) {
                    // Each line after makes a new Stratagem
                    arr[i] = new Stratagem(next.split(regex));
                }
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
        int[][] result =  {getRandomArray(length), getRandomArray(length), getRandomArray(length), getRandomArray(length)};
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

    /*
    Printing tools, I'm assuming only 4 players currently, I'll have to update
    this if I'm going to add support for solo, duo, trio
    */
    private static void printLoadout(Stratagem[] master, int[] chosen) {
        for (int j = 1; j < 5; j++) {
            System.out.println("Player " + j + "'s Loadout: ");
            System.out.println("----------------------------");
            for (int i = 0; i < 4; i++) {
                System.out.println(master[chosen[i + ((j - 1) * 4)]]);
            }
            System.out.println("");
        }
        
        
        
    }

    private static int[][] readPlayerLists(File f) {
        int[][] result = new int[4][LIST_LENGTH];
        // Read in a line at a time, until EOF, scanner auto-closes
        try (Scanner scanIn = new Scanner(f)) {
            int i = -1;
            // Split the CSV on commas
            String regex = "[,]";
            while(scanIn.hasNextLine()) {
                String next = scanIn.nextLine();
                // Skip line one
                if(i >= 0) {
                    // Each line after has one value for each list in result
                    // I'm just trusting good input, this isn't production code
                    String[] temp = (next.split(regex));
                    result[0][i] = Integer.parseInt(temp[0]);
                    result[1][i] = Integer.parseInt(temp[1]);
                    result[2][i] = Integer.parseInt(temp[2]);
                    result[3][i] = Integer.parseInt(temp[3]);
                }
                i++;
            }
            return result;
        // Ideally I never try and hand it an improper file
        } catch (FileNotFoundException e) {
            System.out.print("File not found, fix your code. L");
            return null;
        }
    }

    private static int[] loadoutSelect(String setting, int[] out, int[][] prioLists, Stratagem[] stratList) {
        switch (setting) {
            case "I" -> {
                // This'll probably be an easier start, individual checks, itarate through all
                // four lists, picking things to fill the most important categories by bools alone
                for (int i = 0; i < 4; i++) {
                    int[] currentPlayer = prioLists[i];
                    
                    // Find the first instance of a support weapon, and get it's index in currentPlayer
                    int supportIndex = findSupportWeapon(stratList, currentPlayer);
                    
                    // Find a backpack, if the support weapon isn't one already
                    int backpackIndex = -1;
                    int bonusIndex;
                    // Gotta keep it to one vechicle only
                    boolean vechiclePresent = false;
                    if(!stratList[currentPlayer[supportIndex]].isBackpack) {
                        backpackIndex = findBackpack(stratList, currentPlayer);
                        bonusIndex = 5; // I'm cheating if statements out of my code
                    } else {
                        // Else fill in something else useful
                        bonusIndex = findBonus(stratList, currentPlayer);
                        vechiclePresent = stratList[currentPlayer[bonusIndex]].isVechicle;
                    }

                    // Fill their last two slots with something (hopefully) complementary to previous choices
                    int flex1index;
                    int flex2index;
                    if(stratList[currentPlayer[supportIndex]].isAT) {
                        // Find the first flex slot, then update if I've placed a vechicle, then fill the second
                        flex1index = findFlex(false, stratList, currentPlayer, bonusIndex, -1, vechiclePresent);
                        vechiclePresent = stratList[currentPlayer[bonusIndex]].isVechicle || stratList[currentPlayer[flex1index]].isVechicle;
                        flex2index = findFlex(false, stratList, currentPlayer, flex1index, bonusIndex, vechiclePresent);
                    } else {
                        // Same as above, just now I'm looking for AT becuase the support weapon isn't AT
                        flex1index = findFlex(true, stratList, currentPlayer, bonusIndex, -1, vechiclePresent);
                        vechiclePresent = stratList[currentPlayer[bonusIndex]].isVechicle || stratList[currentPlayer[flex1index]].isVechicle;
                        flex2index = findFlex(true, stratList, currentPlayer, flex1index, bonusIndex, vechiclePresent);
                    }

                    // Set the values in the output list to each chosen strategem
                    out[i * 4] = currentPlayer[supportIndex];
                    if (backpackIndex != -1) {
                        out[(i * 4) + 1] = currentPlayer[backpackIndex];
                    } else {
                        out[(i * 4) + 1] = currentPlayer[bonusIndex];
                    }
                    out[(i * 4) + 2] = currentPlayer[flex1index];
                    out[(i * 4) + 3] = currentPlayer[flex2index];

                }
            }

            case "D" -> {
                // Probably close to the scheduling problem, I need for each
                // member of the team to get things that cover all categories to some level of
                // completeness, and then withinn those categories have some things
                // ranked higher than others, for optimality
                
            }

            default -> {
                // Currently just choosing the top choices for each to print
                System.arraycopy(prioLists[0], 0, out, 0, 4);
                System.arraycopy(prioLists[1], 0, out, 4, 4);
                System.arraycopy(prioLists[2], 0, out, 8, 4);
                System.arraycopy(prioLists[3], 0, out, 12, 4);
            }
        }

        return out;
    }

    // Loop through the provided priority list, and return the first index of a support weapon
    private static int  findSupportWeapon(Stratagem[] stratList, int[] prioList) {
        for (int j = 0; j < prioList.length; j++) {
            if(stratList[prioList[j]].isSupportWeapon) {
                return j;
            }
        }
        // Should be impossible, but if it happens, pick a default fallback
        return 20;
    }

    // Find the first instance of a non-support weapon backpack
    private static int  findBackpack(Stratagem[] stratList, int[] prioList) {
        for (int j = 0; j < prioList.length; j++) {
            // store temp var to lower array acceses
            Stratagem current = stratList[prioList[j]];
            if(current.isBackpack && !current.isSupportWeapon) {
                return j;
            }
        }
        // Should be impossible, but if it happens, pick a default fallback
        return 58;
    }

    // Find the first instance of a non-support weapon, non-backpack, and not already picked AOE or AT solution
    // *NEW* also checks to not put two vechicles in a loadout
    private static int  findFlex(boolean isForAT, Stratagem[] stratList, int[] prioList, int ban1, int ban2, boolean vechicleDisallowed) {
        // First, am I finding an AT or AOE stratagem
        if (isForAT) {
            // Find an AT strategem
            for (int j = 0; j < prioList.length; j++) {
                Stratagem current = stratList[prioList[j]];
                // Vechicles are mutually exclusive
                if (vechicleDisallowed && current.isVechicle) {
                    continue;
                }
                if (current.isAT && !current.isSupportWeapon && !current.isBackpack) {
                    // Can't pick the same thing twice
                    if (j != ban1 && j != ban2) {
                        return j;
                    }
                }
            }
            // Should be impossible, but if it can't find one, pick a default fallback
            if (ban1 == 0 || ban2 == 0) {
                return 1;
            } else {
                return 0;
            }
        } else {
            // Find AOE
            for (int j = 0; j < prioList.length; j++) {
                Stratagem current = stratList[prioList[j]];
                // Vechicles are mutually exclusive
                if (vechicleDisallowed && current.isVechicle) {
                    continue;
                }
                if(current.isAOE && !current.isSupportWeapon && !current.isBackpack) {
                    // Can't pick the same thing twice
                    if (j != ban1 && j != ban2) {
                        return j;
                    }
                }
            }
            // Should be impossible, but if it doesn't find something, pick a default fallback
            if (ban1 == 3 || ban2 == 3) {
                return 4;
            } else {
                return 3;
            }
        }
    }

    // Find the first instance of a non-support weapon, non-backpack stratagem that's either CC or survivablility
    private static int  findBonus(Stratagem[] stratList, int[] prioList) {
        for (int j = 0; j < prioList.length; j++) {
            Stratagem current = stratList[prioList[j]];
            if((current.isCC || current.isSurvivability) && !current.isSupportWeapon && !current.isBackpack) {
                    return j;
            }
        }
        // Should be impossible, but if it happens, pick a default fallback
        return 5;
    }

}