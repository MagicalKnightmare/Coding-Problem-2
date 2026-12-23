### Some notes
Some files have come and gone as the project progressed, so if you see old references to file names in Main and are wondering where they went, they 
were probably temp data or empty and I removed them when they became irrelevant.

ALSO, updates to the csv files come from google sheets, so I export a new file each time, so instead of a few line changes they'll read as fully replaced
this isn't worth the effort to fix

## Documentation
I'm going to format this based off of C header files I guess?

### Main.java

_**private static final int LIST_LENGTH**_
- A constant that I use to keep track of all my list lengths, and update their initializations easily

_**public static void main(String[] args)**_
- main

_**private static Stratagem[] readMaster(File f, Stratagem[] arr)**_
- Reads in my list of stratagems and all their associated data from masterList.csv

***private static int[][] randomizePrioLists(int length)***
- A wrapper to bundle four calls to getRandomArray into one 2d array. This gives me four completely random priority lists I can feed into the algorithm

***private static int[] getRandomArray(int length)***
- Gets an array of length length, that has elements 0 through length in random order

***private static void printLoadout(Stratagem[] master, int[] chosen)***
- Printing tools, places the final output cleanly into std.out to be easily read, the list chosen is what loadoutSelect makes and calls "out"

***private static int[][] readPlayerLists(File f)***
- Reads in a set of four priority lists from realData.csv, this was gathered by me asking my friends who play Helldivers 2 to rank all* 94 stratagems
in a google sheet, then I took that ranking, translated it to an ordering of the indexes I assigned each one in the master list, and put it in csv format

***private static int[] loadoutSelect(String setting, int[][] prioLists, Stratagem[] stratList)***
- This is the actual algorithm, takes in some command line arguments on what it should be doing exactly, the priority lists either from the random functions
or from reading the player lists, and the master list of stratagem objects. Out comes an int array of size 16 that is the index in the master list
of the chosen stratagems for each player, in order.

***private static int  findSupportWeapon(Stratagem[] stratList, int[] prioList)***
- Helper for loadoutSelect, gets the first instance of a support weapon found in the input priority list

***private static int  findBackpack(Stratagem[] stratList, int[] prioList)***
- Helper for loadoutSelect, gets the first instance of a backpack found in the input priority list

***private static int  findFlex(boolean isForAT, Stratagem[] stratList, int[] prioList, int ban1, int ban2, boolean vechicleDisallowed)***
- Helper for loadoutSelect, gets the first instance of an Anti-Tank stratagem (if isForAT is true), or the first instance of an AOE stratagem (if false)
found in the input priority list, that also doesn't share an index with ban1 or ban2, and isn't a vechicle if vechicleDisallowed is true

***private static int  findBonus(Stratagem[] stratList, int[] prioList)***
- Helper for loadoutSelect, gets the first instance of a crowd control or survivability stratagem found in the input priority list


### Stratagem.java

String name; - the name of the stratagem

String color; - mainly flavor text for printing the final output

// Various facts about each stratagem I transcribed/assigned (some are kinda subjective) take up all the booleans
    
boolean isCC; 
- CC is for "Crowd Control". stuns, slows, etc.

boolean isAT;
- Anti-tank, does it hit big things hard?

boolean isAOE;
- Area of Effect, does it deal with crowds?

boolean isBackpack;
- Does it occupy the backpack slot?

boolean isSupportWeapon;
- Does it occupy the support weapon slot?

boolean isMovement;
- Does it make you and/or others move faster?

boolean isSurvivability;
- Is it primarily responsible for extending how long you or your team lives?

boolean isVehicle;
- Is it a Vehicle?

***public Stratagem(String[] input)***
- The constructor for a Stratagem object, entirely built around getting string arrays from reading the masterList

***public void printBools()***
- a debug function to spit out all the bools associated with a particular Stratagem

***public String toString()***
- Prints the name and designated color of a Stratagem

### masterList.csv
- the full list of stratagem objects and their data, as compiled and selected by me (some of this is subjective, some objective, I'd say it's pretty fair at the end of the day)

### masterList.txt
- deprecated

### realData.csv
- I asked my friends to rank all the stratagems, and this was their results, to be used as a real-world example of the algorithm
