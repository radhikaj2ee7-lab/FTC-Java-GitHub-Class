package sourya.session03classesobjects;

public class RobotMain {

    public static void main(String[] args){
    Robot badrobot = new Robot("Horrible", 34, 45);

    Robot goodrobot = new Robot("Excelent", 345, 534);

   badrobot.displayInfo();
   goodrobot.displayInfo();
}
}
