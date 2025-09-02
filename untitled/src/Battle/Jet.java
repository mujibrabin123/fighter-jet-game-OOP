package Battle;

import Jets.JetType;

public class Jet {
    private String model;
    private int strength;
    private JetType type;


    private int damage;

    // This is a constructor
    public Jet(String model, int strength) {
        this.model = model;
        this.strength = strength;
    }

    public void setType(JetType type) {
        this.type = type;
    }

    public void attack(Jet opponent) {
        if (strength > 0 && type != null) {
            damage = type.fire();
            opponent.reduceStrength(damage, this);
            System.out.println(model + " attacks " + opponent.getModel() + " using " + type.getTypeName() + " for " + damage + " damage. New strength: " + opponent.getStrength());
        }
    }

    public void attack(Jet opponent, double multiplier){
        if (strength > 0 && opponent.strength > 0 && type != null) {
            damage = (int)(type.fire() * multiplier);
            opponent.reduceStrength(damage, this);
            System.out.println(model + " power-attacks " + opponent.getModel() + " using " + type.getTypeName() + " for " + damage + " damage. New strength: " + opponent.getStrength());
        }
    }

    public void attack(Jet opponent, int multiplier){
        attack(opponent, (double) multiplier);
    }

    public void reduceStrength(int damage, Jet attacker) {
        this.strength -= damage;
        if (this.strength < 0) {
            this.strength = 0;
        }
    }

    public String getModel() {
        return model;
    }

    public int getStrength() {
        return strength;
    }

    public JetType getType() {
        return type;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }
}
