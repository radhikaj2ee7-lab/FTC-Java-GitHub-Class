package sourya.session03classesobjects;

public class Robot {

    private  String robotName;

    private  int batteryLevel;

    private  int aura;

    public Robot(String name, int battery, int aura) {
        this.robotName = name;
        this.batteryLevel = battery;
        this.aura = aura;
    }


    public  void displayInfo(){
         System.out.println("the battery level is" + batteryLevel + "%");
         System.out.println("the robot name is" + robotName);
         System.out.println("the aura is" + aura);
    }


}
