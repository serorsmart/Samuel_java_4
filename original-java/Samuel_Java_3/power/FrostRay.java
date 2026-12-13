
package power;

import dragon.Dragon;

public final class FrostRay extends ElementalPower {
    private int damageAmount = 70;
    private int dexterityCost = 30;
    private int frostBonus = 10;

    public FrostRay() {
        super();
        setDamageAmount(damageAmount);
        setDexterityCost(dexterityCost);
        setType("Frost Ray");
    } // constructor

    public int strike(Dragon caster, ElementalPower power, int attackChoice) {
        int damage = 0;
        int baseHitChance = 55;
        int finalHitChance = 
            baseHitChance + (power.getDexterityCost() / 9) 
            + (attackChoice * 2) 
            - caster.getDexterity() / 9;
        int roll = randNum.nextInt(100) + 1; // 1... 100
        int damageAmount = power.getDamageAmount();

        if(roll >= finalHitChance) { // hit!
            damage = damageAmount + 
            (caster.getStrength() / 8) + 
            (roll >= 90 ? frostBonus : 0) + (attackChoice - 1) * 15;
        }
        else { // miss!
            damage = 0;
        }
        return damage;
    } // strike()
} // class
