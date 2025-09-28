package designpatterns.behavioral.strategyusecase;

public class DefensiveStrategy implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("NPC defends carefully and waits for an opening.");
    }
}
