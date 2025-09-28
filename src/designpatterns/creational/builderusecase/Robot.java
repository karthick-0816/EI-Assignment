package designpatterns.creational.builderusecase;

public class Robot {
    private String head;
    private String body;
    private String legs;
    private String arms;

    public void setHead(String head) { this.head = head; }
    public void setBody(String body) { this.body = body; }
    public void setLegs(String legs) { this.legs = legs; }
    public void setArms(String arms) { this.arms = arms; }

    public void showSpecs() {
        System.out.println("=== Robot Specifications ===");
        System.out.println("Head: " + head);
        System.out.println("Body: " + body);
        System.out.println("Arms: " + arms);
        System.out.println("Legs: " + legs);
    }
}
