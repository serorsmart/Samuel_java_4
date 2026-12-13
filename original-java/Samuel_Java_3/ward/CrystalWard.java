
package ward;

public final class CrystalWard extends MagicWard {
    // attrs
    private int baseProtection = 70;
    private int dexterityCost = 40;
    private int critHit = 95;

    // constructor
    public CrystalWard() {
        super(); // must be called first!
        super.setBaseProtection(baseProtection);
        super.setDexterityCost(dexterityCost);
    }
    
    public void weakenWard(int damage) {
        if(damage >= critHit) {
            setBaseProtection(Math.max(0, getBaseProtection() - (randNum.nextInt(12) + 6)));
        }
    }
} // class
