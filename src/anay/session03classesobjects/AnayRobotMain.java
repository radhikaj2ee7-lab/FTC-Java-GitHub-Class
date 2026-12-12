package anay.session03classesobjects;

public class AnayRobotMain {

    public static void main(String[] args) {

        AnayRobot robot1 = new AnayRobot("Thing 1", 19, 8);
        AnayRobot robot2 = new AnayRobot("Thing 2", 82, 3);

        System.out.println("<<< Robot 1 >>>");
        robot1.displayRobotInfo();

        System.out.println();

        System.out.println("<<< Robot 2 >>>");
        robot2.displayRobotInfo();
    }
}
