package Jets;

public class InterceptorJet extends JetType {

    public InterceptorJet(int firePower, String typeName) {
        super(firePower, typeName);
    }

    @Override
    public int fire() {
        return getFirePower(); // consistent, no variation
    }
}

