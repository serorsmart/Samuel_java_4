
package dragon;

// extends tells the compiler that EmberDrake 'is-a' Dragon
public final class EmberDrake extends Dragon {
    private int minHealth = 100;
    private int bonusHealth = 50;
    private int minStrength = 75;
    private int bonusStrength = 30;
    private int minDexterity = 50;
    private int bonusDexterity = 20;

    public EmberDrake() {
        super();
        setHealth(minHealth + randNum.nextInt(bonusHealth)); // 100 - 149
        setStrength(minStrength + randNum.nextInt(bonusStrength)); // 75 - 104
        setDexterity(minDexterity + randNum.nextInt(bonusDexterity)); // 50 - 69
        setType("Ember Drake");
    } // constructor
    
} // class