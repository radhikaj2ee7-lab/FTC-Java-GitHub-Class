package session03classesobjects;

public class Robot {

    // basic info for the robt
    private String robotName;
    private int batteryLevel;
    private int wheels;

    // constuctor to set up the robot
    public Robot(String name, int battery, int wheelCount) {
        this.robotName = name;
        this.batteryLevel = battery;
        this.wheels = wheelCount;
    }

    // print out all the stats
    public void displayInfo() {
        System.out.println("Robot Name: " + robotName);
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Number of Wheels: " + wheels);
    }

    // move the robot foward
    public void moveForward() {
        System.out.println(robotName + " is moving forward!");
    }

    // turn rigth
    public void turnRight() {
        System.out.println(robotName + " is turning right!");
    }

    // stop moveing
    public void stop() {
        System.out.println(robotName + " has stopped.");
    }

    // returns the curent batery level
    public int getBatteryLevel() {
        return batteryLevel;
    }

    // subtract battery power if theres enogh left
    public void useBattery(int amount) {
        if (amount <= 0 || amount > batteryLevel) {
            System.out.println("Invalid amount or insufficient battery!");
        } else {
            batteryLevel = batteryLevel - amount;
            System.out.println(amount + "% battery used.");
        }
    }
}
