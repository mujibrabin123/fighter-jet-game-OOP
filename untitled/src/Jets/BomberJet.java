package Jets;

import java.util.Random;

public class BomberJet extends JetType {
    private Random random;
     /// constructor
    public BomberJet(int firePower, String typeName) {
        super(firePower, typeName);
        this.random = new Random();
    }

    @Override
    public int fire() {
        int variation = (int)(getFirePower() * 0.2);
        int randomDamage = random.nextInt(variation + 2 + 1) - variation;
        return getFirePower() + randomDamage;
    }
}

