package Levels;

import Battle.Jet;
import Battle.EnemyJet;
import Jets.JetType;

import java.util.List;

public class LevelManager {
    private int currentLevel;
    private final double ENEMY_JET_STRENGTH_MULTIPLIER = 1.5;
    private final double ENEMY_JET_DAMAGE_MULTIPLIER = 1.2;
    private final double JETTYPE_FIREPOWER_MULTIPLIER = 1.2;
    private final int PLAYER_JET_RESET_STRENGTH = 100;
    private int baseEnemyJetStrength;

    public LevelManager() {
        currentLevel = 1;
        baseEnemyJetStrength = 200;
    }

    public void levelUp(EnemyJet enemyJet, List<Jet> playerJets) {
        if (enemyJet.getStrength() <= 0) {
            baseEnemyJetStrength = (int) (baseEnemyJetStrength * ENEMY_JET_STRENGTH_MULTIPLIER);
            enemyJet.setStrength(baseEnemyJetStrength);
        }

        int newAttackPower = (int) (enemyJet.getDefaultAttackPower() * ENEMY_JET_DAMAGE_MULTIPLIER);
        enemyJet.setDefaultAttackPower(newAttackPower);

        System.out.println("New Enemy Jet Strength: " + enemyJet.getStrength() + ", New Attack Power: " + newAttackPower);

        for (Jet jet : playerJets) {
            jet.setStrength(PLAYER_JET_RESET_STRENGTH);

            JetType type = jet.getType();
            if (type != null) {
                int newFirePower = (int) (type.getFirePower() * JETTYPE_FIREPOWER_MULTIPLIER);
                type.setFirePower(newFirePower);
                System.out.println(jet.getModel() + " - Upgraded Jet Type: " + type.getTypeName() + ", New Fire Power: " + newFirePower);
            }
        }

        currentLevel++;
        System.out.println("Entering Airspace Level " + currentLevel + "...");
    }
}
