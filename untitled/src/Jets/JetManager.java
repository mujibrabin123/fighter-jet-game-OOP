package Jets;

import Battle.Jet;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class JetManager<T extends JetType> {
    private List<T> jetTypes;
    private Random random;
// constructor
    public JetManager() {
        jetTypes = new ArrayList<>();
        random = new Random();
    }

    public void addJetType(T jetType) {
        jetTypes.add(jetType);
    }

    public void assignJetTypes(Jet jet1, Jet jet2) {
        // Shuffle logic (manually)
        for (int i = 0; i < jetTypes.size(); i++) {
            int randomIndex = random.nextInt(jetTypes.size());
            T temp = jetTypes.get(i);
            jetTypes.set(i, jetTypes.get(randomIndex));
            jetTypes.set(randomIndex, temp);
        }

        if (jetTypes.size() >= 2) {
            jet1.setType(jetTypes.get(0));
            jet2.setType(jetTypes.get(1));
        }
    }
}
