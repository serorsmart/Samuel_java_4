
package dragon;

// extends tells the compiler that MountainWyrm 'is-a' Dragon
public final class MountainWyrm extends Dragon {
    private int minHealth = 250;
    private int bonusHealth = 75;
    private int minStrength = 175;
    private int bonusStrength = 70;
    private int minDexterity = 20;
    private int bonusDexterity = 20;

    public MountainWyrm() {
        super();
        setHealth(minHealth + randNum.nextInt(bonusHealth)); // 250 - 324
        setStrength(minStrength + randNum.nextInt(bonusStrength));
        setDexterity(minDexterity + randNum.nextInt(bonusDexterity));
        setType("Mountain Wyrm");
    } // constructor
    
} // class