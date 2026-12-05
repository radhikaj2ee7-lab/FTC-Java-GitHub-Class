package session03classesobjects;

public class Robot {

    // varibles for the robot properties
    private String robotName;
    private int batteryLevel;
    private int wheels;

    // contructor to create a new robot
    public Robot(String name, int battery, int wheelCount) {
        robotName = name;
        batteryLevel = battery;
        wheels = wheelCount;
    }

    // shows all the robot detials
    public void displayInfo() {
        String info = "Robot Name: " + robotName + "\n"
                + "Battery Level: " + batteryLevel + "%\n"
                + "Number of Wheels: " + wheels;
        System.out.println(info);
    }

    // makes the robot go foward
    public void moveForward() {
        System.out.println(robotName + " is moving forward!");
    }

    // turns the robt right
    public void turnRight() {
        System.out.println(robotName + " is turning right!");
    }

    // stops the robot from moveing
    public void stop() {
        System.out.println(robotName + " has stopped.");
    }

    // gets the curent battery level
    public int getBatteryLevel() {
        return this.batteryLevel;
    }

    // uses up battery if the ammount is valid
    public void useBattery(int amount) {
        if (amount > 0 && amount <= batteryLevel) {
            batteryLevel = batteryLevel - amount;
            System.out.println(amount + "% battery used.");
            return;
        }
        System.out.println("Invalid amount or insufficient battery!");
    }
}
