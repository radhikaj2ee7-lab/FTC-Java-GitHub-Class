package Tanush.session04inheritance;

public class Robot{
    protected String meat;
    protected String animal;
    protected String drink;
    public void print(){
        System.out.println("My favorite animal is "+ animal + ". My Favorite drink is " + drink + ". My favorite meat is " + meat);
    }
    public static void main(String[] args) {
        robot1 bot = new robot1();
        bot.print();
    }




}
  class robot1 extends Robot{
    public void something(){
        print();
    }
}
