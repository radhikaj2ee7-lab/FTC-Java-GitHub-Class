
package anay.session04inheritance;

class Robot {

    protected String robotName;
    protected int batteryLevel;
    protected int wheelAmount;

    public Robot(String name, int battery, int wheels) {
        robotName = name;
        batteryLevel = battery;
        wheels = wheelAmount;
    }

    public void displayInfo() {
        System.out.println("Robot Name: " + robotName);
        System.out.println("Battery Level: " + batteryLevel + "%");
        System.out.println("Number of Wheels: " + wheelAmount);
    }

    public void moveForward() {
        System.out.println(robotName + " is moving forward.");
    }

    public void stop() {
        System.out.println(robotName + " has stopped.");
    }
}

class ContestRobot extends Robot {

    private int autonomousPoints;

    public ContestRobot(String name, int battery, int wheels, int points) {
        super(name, battery, wheels);
        autonomousPoints = points;
    }

    public void prepareForContest() {
        System.out.println(robotName + " is preparing for a contest!");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Autonomous Points: " + autonomousPoints);
    }
}
