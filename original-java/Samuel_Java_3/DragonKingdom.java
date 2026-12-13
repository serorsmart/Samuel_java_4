import dragon.*;
import power.*;
import ward.*;
import realm.*;
import java.util.Random;

public class DragonKingdom {
    // champion objects
    private static Dragon champion;
    private static ElementalPower championPower;
    private static MagicWard championWard;

    // rival objects
    private static Dragon rival;
    private static ElementalPower rivalPower;
    private static MagicWard rivalWard;

    // realm objects
    private static RealmDisplay herald = new RealmDisplay();
    private static RuneReader oracle = new RuneReader();
    private static Random fate = new Random();
    private static final int MIN = 1;
    private static final int MAX = 3;

    public static void main(String[] args) {
        herald.welcome();
        int again;
        do {
            // Create fresh objects each battle, including full health and wards.
            herald.dragonMenu();
            champion = createDragon(oracle.choose(MIN, MAX));
            herald.powerMenu();
            championPower = createPower(oracle.choose(MIN, MAX));
            herald.wardMenu();
            championWard = createWard(oracle.choose(MIN, MAX));

            rival = createDragon(fate.nextInt(MAX) + 1);
            rivalPower = createPower(fate.nextInt(MAX) + 1);
            rivalWard = createWard(fate.nextInt(MAX) + 1);

            herald.stats("YOUR CHAMPION", champion, championPower, championWard);
            herald.stats("RIVAL DRAGON", rival, rivalPower, rivalWard);

            int round = 1;
            while(champion.getHealth() > 0 && rival.getHealth() > 0) {
                herald.round(round, champion, rival);
                herald.attackMenu();
                int spellChoice = oracle.choose(MIN, MAX);

                // champion's turn
                castSpell("Champion", champion, championPower, rival, rivalWard, spellChoice);

                // rival's turn, only if still alive
                if(rival.getHealth() > 0) {
                    int rivalChoice = fate.nextInt(MAX) + 1;
                    castSpell("Rival", rival, rivalPower, champion, championWard, rivalChoice);
                }
                round++;
            } // while

            herald.result(champion.getHealth() > 0);
            herald.replayMenu();
            again = oracle.choose(1, 2);
        } while(again == 1); // play again!

        herald.farewell();
    } // main()

    private static void castSpell(String side, Dragon caster, ElementalPower spell,
                                  Dragon target, MagicWard shield, int spellChoice) {
        int rawDamage = spell.strike(caster, spell, spellChoice);
        int absorbed = Math.min(rawDamage, shield.getBaseProtection() / 10);
        int damage = rawDamage - absorbed;
        if(damage > 0) {
            target.takeDamage(damage);
            shield.weakenWard(damage);
        }
        herald.turnStats(side, caster, spell, target, shield, spellChoice, damage, absorbed);
    } // castSpell()

    // helper methods: parent types can reference any of their child classes
    private static Dragon createDragon(int pick) {
        switch(pick) {
            case 1: return new EmberDrake();
            case 2: return new MountainWyrm();
            case 3: return new StormWyvern();
            default: throw new IllegalArgumentException("Unknown dragon");
        } // switch
    } // createDragon()

    private static ElementalPower createPower(int pick) {
        switch(pick) {
            case 1: return new FireBreath();
            case 2: return new FrostRay();
            case 3: return new ThunderRoar();
            default: throw new IllegalArgumentException("Unknown power");
        } // switch
    } // createPower()

    private static MagicWard createWard(int pick) {
        switch(pick) {
            case 1: return new MistWard();
            case 2: return new RuneWard();
            case 3: return new CrystalWard();
            default: throw new IllegalArgumentException("Unknown ward");
        } // switch
    } // createWard()
} // class
