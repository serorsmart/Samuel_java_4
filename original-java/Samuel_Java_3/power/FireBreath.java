
package power;

import dragon.Dragon;

public final class FireBreath extends ElementalPower {
    private int damageAmount = 50;
    private int dexterityCost = 20;

    public FireBreath() {
        super();
        setDamageAmount(damageAmount);
        setDexterityCost(dexterityCost);
        setType("Fire Breath");
    } // constructor

    public int strike(Dragon caster, ElementalPower power, int attackChoice) {
        int damage = 0;
        int baseHitChance = 50;
        int finalHitChance = 
            baseHitChance + (power.getDexterityCost() / 10) 
            + (attackChoice * 2) 
            - caster.getDexterity() / 10;
        int roll = randNum.nextInt(100) + 1; // 1... 100

        if(roll >= finalHitChance) { // hit!
            damage = power.getDamageAmount() + caster.getStrength() / 10 + (attackChoice - 1) * 15;
        }
        else { // miss!
            damage = 0;
        }
        return damage;
    } // strike()
} // class
