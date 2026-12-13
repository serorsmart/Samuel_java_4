
package power;

import dragon.Dragon;

public final class ThunderRoar extends ElementalPower {
    private int damageAmount = 110;
    private int dexterityCost = 50;
    private int thunderBonus = 20;

    public ThunderRoar() {
        super();
        setDamageAmount(damageAmount);
        setDexterityCost(dexterityCost);
        setType("Thunder Roar");
    } // constructor

    public int strike(Dragon caster, ElementalPower power, int attackChoice) {
        int damage = 0;
        int baseHitChance = 58;
        int finalHitChance = 
            baseHitChance + (power.getDexterityCost() / 8) 
            + (attackChoice * 2) 
            - caster.getDexterity() / 8;
        int roll = randNum.nextInt(100) + 1; // 1... 100

        if(roll >= finalHitChance) { // hit!
            damage = power.getDamageAmount() + 
            (caster.getStrength() / 7) +
            (roll >= 95 ? thunderBonus : 0) + (attackChoice - 1) * 15;
        }
        else { // miss!
            damage = 0;
        }
        return damage;
    } // strike()
} // class
