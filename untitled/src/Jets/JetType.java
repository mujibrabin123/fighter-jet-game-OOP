package Jets;

public abstract class JetType {
    private int firePower;
    private String typeName;

    public JetType(int firePower, String typeName) {
        this.firePower = firePower;
        this.typeName = typeName;
    }

    public abstract int fire();

    public int getFirePower() {
        return firePower;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setFirePower(int firePower) {
        this.firePower = firePower;
    }
}

