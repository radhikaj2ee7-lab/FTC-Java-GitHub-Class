package anay.session03classesobjects;

public class AnayRobot {

    private String robotName;
    private int batteryLevel;
    private int wheels;

    public AnayRobot(String name, int battery, int wheelAmount) {
        this.robotName = name;
        this.batteryLevel = battery;
        this.wheels = wheelAmount;
    }

    public void displayRobotInfo() {
        System.out.println("Robot Name: " + robotName);
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Number of Wheels: " + wheels);
    }
}
