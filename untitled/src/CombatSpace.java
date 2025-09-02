import Battle.Jet;
import Battle.EnemyJet;
import Levels.LevelManager;
import Jets.*;

import java.util.Arrays;
import java.util.Scanner;

public class CombatSpace {
    private Jet jet1, jet2;
    private EnemyJet enemyJet;
    private JetManager<JetType> jetManager;
    private Scanner scanner;

    private final int pause = 1000;
    private LevelManager levelManager;

    public CombatSpace() {
        jetManager = new JetManager<>();
        levelManager = new LevelManager();
        scanner = new Scanner(System.in);
        initializeJets();
        startCombat();
    }

    private void initializeJets() {
        System.out.println("Enter name for Jet 1: ");
        String jet1Name = scanner.nextLine();
        jet1 = new Jet(jet1Name, 100);

        System.out.println("Enter name for Jet 2: ");
        String jet2Name = scanner.nextLine();
        jet2 = new Jet(jet2Name, 100);

        enemyJet = new EnemyJet("Enemy Stealth Raider");

        addJetTypes();
        jetManager.assignJetTypes(jet1, jet2);
    }

    private void addJetTypes() {
        jetManager.addJetType(new StealthJet(15, "StealthJet"));
        jetManager.addJetType(new BomberJet(20, "BomberJet"));
        jetManager.addJetType(new InterceptorJet(10, "InterceptorJet"));
    }

    private void startCombat() {
        while (jet1.getStrength() > 0 || jet2.getStrength() > 0) {
            runCombat();

            if (enemyJet.getStrength() <= 0) {
                System.out.println("Enemy jet destroyed! Advancing to next airspace...");

                System.out.println("Continue to next level? (Y/N): ");
                String input = scanner.nextLine().trim().toUpperCase();

                if (input.equals("N")) {
                    System.out.println("Mission aborted. Game Over.");
                    break;
                } else if (input.equals("Y")) {
                    levelManager.levelUp(enemyJet, Arrays.asList(jet1, jet2));
                } else {
                    System.out.println("Invalid input. Mission terminated.");
                    break;
                }

            } else if (jet1.getStrength() <= 0 && jet2.getStrength() <= 0) {
                System.out.println("All jets down! Mission failed.");
                break;
            }
        }
    }

    private void runCombat() {
        Thread jet1Thread = new Thread(() -> {
            while (jet1.getStrength() > 0 && enemyJet.getStrength() > 0) {
                jet1.attack(enemyJet);
                sleep(pause);

                if (enemyJet.getStrength() > 0) {
                    enemyJet.attack(jet1);
                    jet1.attack(enemyJet, 1);
                }

                sleep(pause);
            }
        }, "Jet1-Thread");

        Thread jet2Thread = new Thread(() -> {
            while (jet2.getStrength() > 0 && enemyJet.getStrength() > 0) {
                jet2.attack(enemyJet);
                sleep(pause);

                if (enemyJet.getStrength() > 0) {
                    enemyJet.attack(jet2);
                    jet2.attack(enemyJet, 1.5);
                }

                sleep(pause);
            }
        }, "Jet2-Thread");

        jet1Thread.start();
        jet2Thread.start();

        try {
            jet1Thread.join();
            jet2Thread.join();
        } catch (InterruptedException e) {
            System.out.println("Combat thread interrupted.");
        }
    }

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            System.out.println("Sleep interrupted.");
        }
    }

    public static void main(String[] args) {
        new CombatSpace();
    }
}

