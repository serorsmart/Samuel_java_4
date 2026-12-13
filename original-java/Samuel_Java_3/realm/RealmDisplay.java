package realm;

import dragon.*;
import power.*;
import ward.*;

public class RealmDisplay {
    private final String RESET = "\u001B[0m";
    private final String GOLD = "\u001B[33m";
    private final String CYAN = "\u001B[36m";
    private final String GREEN = "\u001B[32m";
    private final String RED = "\u001B[31m";
    private final String LINE = "======================================================";
    private final String[] spells = {"Spark", "Surge", "Ancient Fury"};

    public void welcome() {
        System.out.println(GOLD + LINE);
        System.out.println("         DRAGON KINGDOM: BATTLE OF THE REALMS");
        System.out.println(LINE + RESET);
        // ASCII art #1: a dragon
        System.out.println(CYAN + "        /\\              /\\");
        System.out.println("       /  \\___/\\____/\\_/  \\");
        System.out.println("      /      /  o  o  \\    \\");
        System.out.println("     /_/\\__/\\   ^^   /\\__/\\_\\");
        System.out.println("             \\  __  /");
        System.out.println("            / \\____/ \\");
        System.out.println("           /__      __\\" + RESET);
        System.out.println("  The ancient realms await your dragon champion.");
    } // welcome()

    public void dragonMenu() {
        System.out.println(CYAN + "\n[1/3] CHOOSE YOUR DRAGON" + RESET);
        System.out.println("  1) Ember Drake     - balanced flame warrior");
        System.out.println("  2) Mountain Wyrm   - mighty, slower guardian");
        System.out.println("  3) Storm Wyvern    - agile sky hunter");
    } // dragonMenu()

    public void powerMenu() {
        System.out.println(CYAN + "\n[2/3] CHOOSE YOUR ELEMENTAL POWER" + RESET);
        System.out.println("  1) Fire Breath    | damage 50  | cost 20");
        System.out.println("  2) Frost Ray      | damage 70  | cost 30");
        System.out.println("  3) Thunder Roar   | damage 110 | cost 50");
    } // powerMenu()

    public void wardMenu() {
        // ASCII art #2: a magical shield
        System.out.println(GOLD + "\n          .-----------.");
        System.out.println("          |     *     |");
        System.out.println("          |    / \\    |");
        System.out.println("          \\    -*-    /");
        System.out.println("           \\         /");
        System.out.println("            '---V---'" + RESET);
        System.out.println(CYAN + "[3/3] CHOOSE YOUR MAGIC WARD" + RESET);
        System.out.println("  1) Mist Ward      | protection 30 | cost 20");
        System.out.println("  2) Rune Ward      | protection 50 | cost 30");
        System.out.println("  3) Crystal Ward   | protection 70 | cost 40");
    } // wardMenu()

    public void stats(String title, Dragon dragon, ElementalPower spell, MagicWard shield) {
        System.out.println(GOLD + "\n" + LINE + "\n  " + title + ": " + dragon.getType() + RESET);
        System.out.printf("  Vitality: %-4d Strength: %-4d Agility: %d%n",
            dragon.getHealth(), dragon.getStrength(), dragon.getDexterity());
        System.out.printf("  Power: %s | damage %d | cost %d%n", spell.getType(), spell.getDamageAmount(), spell.getDexterityCost());
        System.out.printf("  Ward: %s | protection %d | cost %d%n", wardName(shield), shield.getBaseProtection(), shield.getDexterityCost());
    } // stats()

    public void round(int round, Dragon champion, Dragon rival) {
        System.out.println(GOLD + "\n" + LINE);
        System.out.printf("  ROUND %d%n", round);
        System.out.println(LINE + RESET);
        System.out.printf(GREEN + "  Champion: %-18s HP %3d%n" + RESET, champion.getType(), champion.getHealth());
        System.out.printf(RED + "  Rival:    %-18s HP %3d%n" + RESET, rival.getType(), rival.getHealth());
    } // round()

    public void attackMenu() {
        System.out.println(CYAN + "\n  CHANNEL YOUR POWER" + RESET);
        System.out.println("  1) Spark        - quick and accurate");
        System.out.println("  2) Surge        - extra 15 damage");
        System.out.println("  3) Ancient Fury - extra 30 damage, harder to land");
    } // attackMenu()

    public void turnStats(String side, Dragon caster, ElementalPower spell, Dragon target,
                          MagicWard shield, int choice, int damage, int absorbed) {
        System.out.printf(CYAN + "\n  %s %s channels %s (%s).%n" + RESET,
            side, caster.getType(), spell.getType(), spells[choice - 1]);
        if(damage > 0) {
            System.out.printf("  Damage: %d | ward absorbed: %d%n", damage, absorbed);
        }
        else {
            System.out.println("  The spell misses or is blocked!");
        }
        System.out.printf("  %s has %d HP | %s protection: %d%n",
            target.getType(), target.getHealth(), wardName(shield), shield.getBaseProtection());
    } // turnStats()

    private String wardName(MagicWard shield) {
        if(shield instanceof MistWard) return "Mist Ward";
        if(shield instanceof RuneWard) return "Rune Ward";
        return "Crystal Ward";
    } // wardName()

    public void result(boolean won) {
        System.out.println(GOLD + "\n" + LINE + RESET);
        System.out.println(won ? GREEN + "  VICTORY! Your champion rules the realm!" : RED + "  DEFEAT! The rival claims the realm.");
        System.out.println(GOLD + LINE + RESET);
    } // result()

    public void replayMenu() {
        System.out.println(CYAN + "\n  ENTER THE REALM AGAIN?" + RESET);
        System.out.println("  1) Play again");
        System.out.println("  2) Leave the realm");
    } // replayMenu()

    public void farewell() {
        System.out.println(GOLD + "  May your wings carry you safely home. Thank you for playing!" + RESET);
    } // farewell()
} // class
