package Tanush.session03classesobjects;

public class Robot {
    private String name;
    private int age;
    private String ability;

    public Robot(String robotName, int robotAge, String robotAbility) {
        this.name = robotName;
        this.age = robotAge;
        this.ability = robotAbility;
    }

    public void print() {
        System.out.println("robot name is " + name);
        System.out.println("Robot age is " + age);
        System.out.println("Robot ability is " + ability);
    }
}
