
package dragon; // tells the compiler that we are in a package!

import java.util.Random; // a tool!

// abstract means: this class cannot be directly instantiated!
// it makes it a super/base/parent class
// it holds all the common elements for the children
public abstract class Dragon {
    protected Random randNum = new Random();
    protected int health;
    protected int strength;
    protected int dexterity;
    protected String type;
    
    public Dragon() {} // zero arg constructor

    //===============>>
    //== getters ==>>
    public int getHealth() {
        return this.health < 0 ? 0 : this.health;
        /*
            if(this.health < 0) {
                return 0;
            }
            else {
                return this.health;
            }
        */
    }

    public int getStrength() {
        return this.strength;
    }

    public int getDexterity() {
        return this.dexterity;
    }

    public String getType() {
        return this.type;
    }

    //===============>>
    //== setters ==>>
    public final void setHealth(int health) {
        this.health = health;
    }

    public final void setStrength(int strength) {
        this.strength = strength;
    }

    public final void setDexterity(int dexterity) {
        this.dexterity = dexterity;
    }

    public final void setType(String type) {
        this.type = type;
    }

    public void takeDamage(int damageAmount) {
        this.health -= damageAmount;
    } // takeDamage()

} // class
