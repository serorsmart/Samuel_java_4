
package ward;

public final class RuneWard extends MagicWard {
    // attrs
    private int baseProtection = 50;
    private int dexterityCost = 30;
    private int critHit = 75;

    // constructor
    public RuneWard() {
        super(); // must be called first!
        super.setBaseProtection(baseProtection);
        super.setDexterityCost(dexterityCost);
    }
    
    public void weakenWard(int damage) {
        if(damage >= critHit) {
            setBaseProtection(Math.max(0, getBaseProtection() - (randNum.nextInt(10) + 5)));
        }
    }
} // class
