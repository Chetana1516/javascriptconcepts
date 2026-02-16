class vechile
{
    String name1;
    String regno1;
    double price1;
    String color1;

    vechile(String vName, String rNo, double p,String col)
    {
        name1 = vName;
        regno1 = rNo;
        price1 = p;
        color1 = col;
    }
    public void vdetails(String color)
    {
        System.out.println(name1+" "+regno1+" "+price1+" "+color1);
    }
}

public class vehicle {
    public static void main(String[] args) {
        vechile v1 = new vechile("java bike", "KA15MC1998", 150000,"blue");
        v1.vdetails("blue");
    }

}
