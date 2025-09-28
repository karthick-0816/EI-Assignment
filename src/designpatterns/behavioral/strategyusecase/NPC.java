package designpatterns.behavioral.strategyusecase;

public class NPC {
    private AttackStrategy strategy;

    public void setStrategy(AttackStrategy strategy) {
        this.strategy = strategy;
    }

    public void performAttack() {
        if (strategy != null) {
            strategy.attack();
        } else {
            System.out.println("No strategy assigned. NPC is idle.");
        }
    }
}
