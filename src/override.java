class a1
{
    public void moblie()
    {
        System.out.println("Nokia c1");
    }
}
class b1 extends a1
{
    @Override
    public void moblie()
    {
        System.out.println("Sumsung");
    }
}

public class override
{
    public static void main(String[] args)
    {
        b1 obj=new b1();
        obj.moblie();

    }
}
