
package power;

import dragon.*;
import java.util.Random;

public abstract class ElementalPower {
    protected Random randNum = new Random();
    protected int damageAmount;
    protected int dexterityCost;
    protected String type;

    public ElementalPower() {}

    //================>>
    //== getters ==>>
    public int getDamageAmount() {
        return this.damageAmount;
    } // getDamageAmount()

    public int getDexterityCost() {
        return this.dexterityCost;
    } // getDexterityCost

    public String getType() {
        return this.type;
    } // getType()

    // polymorphic = many forms
    public abstract int strike(Dragon caster, ElementalPower power, int attackChoice); 

    //================>>
    //== setters ==>>
    public final void setDamageAmount(int damageAmount) {
        this.damageAmount = damageAmount;
    } // setDamageAmount()

    public final void setDexterityCost(int dexterityCost) {
        this.dexterityCost = dexterityCost;
    } // setDexterityCost()

    public final void setType(String type) {
        this.type = type;
    } // setType()
    
} // class
