class A
{
    public void demo1()
    {
        System.out.println("Grand parent");
    }
}
class B extends A
{
    public void demo2()
    {
        System.out.println("parent");
    }
}
class c extends B
{
    public void demo3()
    {
        System.out.println("child");
    }
}

public class multiinheritances {
    public static void main(String[] args){
c obj = new c();
obj.demo1();
obj.demo2();
obj.demo3();
}

}
