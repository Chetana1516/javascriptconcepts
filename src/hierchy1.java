class Car2
{
    String fuel; // variable declaration it is a instances variable
    int no_of_seat;
    Car2(String fuel, int no_of_seat)
    {
        this.fuel=fuel;
        this.no_of_seat=no_of_seat;
    }
    public void A()
    {
        System.out.println(fuel+" "+no_of_seat);
    }
}
class safari extends Car2
{
    String color2;
    double price2;
    String model2;
    safari( String color2, double price2,String model2,String fuel,int no_of_seat)
    {
        this.color2=color2;
        this.price2=price2;
        this.model2=model2;
        super(fuel,no_of_seat);
    }
    public void B()
    {
        System.out.println(color2+" "+price2+" "+model2);
    }
}
class thar extends Car2
{

    String color;
    double price;
    String model;
    thar( String color,String model,double price,String fuel,int no_of_seat)
    {
        super(fuel,no_of_seat);
        this.color=color;
        this.price=price;
        this.model=model;

    }
        public void C()
        {
            System.out.println(color+" "+price+" "+model);
        }
    }

public class hierchy1
{
    public static void main(String[] args)
    {
       safari s=new safari("blue",3000,"2025wc","cng",5);
       s.A();
       s.B();
        thar r=new thar("blue","2025wx",60000,"petrol",5);
        r.A();
        r.C();
    }
}
