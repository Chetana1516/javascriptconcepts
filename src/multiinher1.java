class vehicle1
{
    String color2;
    vehicle1(String color2)
    {
        this.color2=color2;
    }
    public void A()

    {
        System.out.println(color2);
    }
}
class car1 extends vehicle1
{
    String regno; // instances variable
    double price; //same
    car1(String regno, double price,String color2) // inside the parameters local variable
    {
        super(color2);
       this.regno=regno;
       this.price=price;
}
public void  B()


{
    System.out.println(regno+" "+price+" "+color2);
}
}
class bike1 extends car1
{
    String name;
    bike1(String name,String regno,double price,String color2)
    {
        super(regno,price,color2);
     this.name=name;
    }
    public void C()

    {
        System.out.println(name+" "+regno+" "+price+" "+color2);
    }
}

public class multiinher1 {
    public static void main(String[] args) {
       bike1  obj = new bike1("java","KA15u2341",30000,"blue");
       obj.A();
       obj.B();
       obj.C();
    }

}
