public class Stratagem {
    String name;
    String color;
    boolean isCC;
    boolean isAT;
    boolean isAOE;
    boolean isBackpack;
    boolean isSupportWeapon;
    boolean isMovement;
    boolean isSurvivability;
    boolean isVechicle;

    /*
    Constructor for the Stratagem object, takes a string array I get from
    splitting the CSV results
    */
    public Stratagem(String[] input) {
        this.name = input[1];
        this.color = input[2];
        // CSV has the values as TRUE and FALSE, parseBoolean makes those bool values
        boolean[] boolList = new boolean[8];
        for (int i = 3; i < input.length; i++) {
            boolList[i-3] = Boolean.parseBoolean(input[i]);
        }
        
        this.isCC = boolList[0];
        this.isAT = boolList[1];
        this.isAOE = boolList[2];
        this.isBackpack = boolList[3];
        this.isSupportWeapon = boolList[4];
        this.isMovement = boolList[5];
        this.isSurvivability = boolList[6];
        this.isVechicle = boolList[7];
    }

    public void printBools() {
        System.out.println(isCC + "\n" + isAT + "\n" + isAOE + "\n" + isBackpack + "\n" + isSupportWeapon + "\n" + isMovement + "\n" + isSurvivability + "\n" + isVechicle);
    }

    @Override
    public String toString() {
        return name + " - " + color;
    }
}
