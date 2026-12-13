
package ward;

import java.util.Random;

public abstract class MagicWard {
    // attrs (is the data of the class)
    protected int baseProtection;
    protected int dexterityCost;
    protected Random randNum = new Random();

    // constructor
    public MagicWard() {}

    // getters
    public int getBaseProtection() {
        return this.baseProtection;
    } // getBaseProtection()
    public int getDexterityCost() {
        return this.dexterityCost;
    } // getDexterityCost()

    // setters
    public final void setBaseProtection(int baseProtection) {
        this.baseProtection = baseProtection;
    } // setBaseProtection()
    public final void setDexterityCost(int dexterityCost) {
        this.dexterityCost = dexterityCost;
    } // setDexterityCost()

    // another polymorphic example for the kids in the back!
    public abstract void weakenWard(int damage);
    
} // class
