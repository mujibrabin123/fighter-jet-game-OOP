package Battle;

public class EnemyJet extends Jet {
    private int defaultAttackPower;

    public EnemyJet(String model) {
        super(model, 180);
        this.defaultAttackPower = 10;
    }

    @Override
    public void attack(Jet opponent) {
        if (getStrength() > 0 && opponent.getStrength() > 0) {
            opponent.reduceStrength(defaultAttackPower, this);
            System.out.println(getModel() + " attacks " + opponent.getModel() +
                    " with default weapon for " + defaultAttackPower + " damage. New strength: " +
                    opponent.getStrength());
        }
    }

    public int getDefaultAttackPower() {
        return defaultAttackPower;
    }

    public void setDefaultAttackPower(int defaultAttackPower) {
        this.defaultAttackPower = defaultAttackPower;
    }
}
