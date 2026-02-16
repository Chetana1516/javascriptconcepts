interface G
{
    void geet();
}
class demo5 implements G
{
    public void geet()
    {
        System.out.println("interface in java");
    }
}
public class interface1
{
    public static void main(String[] args) {
        demo5 obj=new demo5();
        obj.geet();
    }
}
