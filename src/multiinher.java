class class1
{
    public void A()
    {
        System.out.println("Grand parents");
    }
}

class class2 extends class1
{
    public void B()
    {
        System.out.println("parents");
    }
}

class class3 extends class2
{
    public void C()
    {
        System.out.println("Child");
    }
}

public class multiinher
{
    public static void main(String[] args)
    {
        class3 obj=new class3();
        obj.A();
        obj.B();
        obj.C();
    }
}