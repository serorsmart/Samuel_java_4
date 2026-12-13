
package dragon;

// extends tells the compiler that StormWyvern 'is-a' Dragon
public final class StormWyvern extends Dragon {
    private int minHealth = 150;
    private int bonusHealth = 50;
    private int minStrength = 75;
    private int bonusStrength = 30;
    private int minDexterity = 150;
    private int bonusDexterity = 50;

    public StormWyvern() {
        super();
        setHealth(minHealth + randNum.nextInt(bonusHealth)); // 150 - 199
        setStrength(minStrength + randNum.nextInt(bonusStrength));
        setDexterity(minDexterity + randNum.nextInt(bonusDexterity));
        setType("Storm Wyvern");
    } // constructor
    
} // class