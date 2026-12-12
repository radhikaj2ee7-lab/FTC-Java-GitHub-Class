package anay.session04inheritance;

public class AnayRobotFamily {

    public static void main(String[] args) {

        ContestRobot robot1 =
                new ContestRobot("Thing2", 82, 3, 25);

        System.out.println("<<< Contest Robot >>>");

        robot1.displayInfo();
        robot1.prepareForContest();
        robot1.moveForward();
        robot1.stop();
    }
}
