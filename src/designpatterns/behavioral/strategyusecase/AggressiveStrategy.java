package designpatterns.behavioral.strategyusecase;

public class AggressiveStrategy implements AttackStrategy {
    @Override
    public void attack() {
        System.out.println("NPC attacks aggressively with full force!");
    }
}
