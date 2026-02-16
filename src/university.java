class university1
{
    public void collage(String name,String regno,String subject)
    {
        System.out.println("name: "+name);
        System.out.println("regno: "+regno);
        System.out.println("subject: "+subject);
    }
    public void collage(String sports,String price)
    {
        System.out.println("sports: "+sports);
        System.out.println("price : "+price);
    }
}
public class university
{
    public static void main(String[] args) {
        university1 obj = new university1();
        obj.collage("cricket", "third price");
        obj.collage("chetu","p18ajs23s126","english");
    }
}
