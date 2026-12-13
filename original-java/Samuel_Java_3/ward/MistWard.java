
package ward;

public final class MistWard extends MagicWard {
    // attrs
    private int baseProtection = 30;
    private int dexterityCost = 20;

    // constructor
    public MistWard() {
        super(); // must be called first!
        super.setBaseProtection(baseProtection);
        super.setDexterityCost(dexterityCost);
    }

    public void weakenWard(int damage) {
        // reduce the ward prot by 1 or 2 each turn
        setBaseProtection(Math.max(0, getBaseProtection() - damage / 20));
    } // weakenWard()
    
} // class
