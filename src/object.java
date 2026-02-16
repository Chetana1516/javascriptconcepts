class Car
{
    String name="innova";
    int price=4000000;
    String color="black";
    String model="2003";
    String reg_no="KA04CM1516";
}
class Bike
{
    String name="jupiter";
    int price=25000;
    String color="blue";
}
public class object {
    public static void main(String[] args) {
        Car obj=new Car();
        Bike obj1=new Bike();
        System.out.println("name is " + obj.name + " " + "price is :" + obj.price + " " + "color is :" + obj.color + " " + "model is :" + obj.model+ " " + "reg no is :" + obj.reg_no+" ");
        System.out.println("name is " + obj1.name + " " + "price is :" + obj1.price + " " + " colour is :" + obj1.color+" ");

    }
}