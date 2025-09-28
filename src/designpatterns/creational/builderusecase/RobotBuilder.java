package designpatterns.creational.builderusecase;

public class RobotBuilder {
    private Robot robot;

    public RobotBuilder() {
        robot = new Robot();
    }

    public RobotBuilder buildHead(String headType) {
        robot.setHead(headType);
        return this;
    }

    public RobotBuilder buildBody(String bodyType) {
        robot.setBody(bodyType);
        return this;
    }

    public RobotBuilder buildArms(String armsType) {
        robot.setArms(armsType);
        return this;
    }

    public RobotBuilder buildLegs(String legsType) {
        robot.setLegs(legsType);
        return this;
    }

    public Robot build() {
        return robot;
    }
}
