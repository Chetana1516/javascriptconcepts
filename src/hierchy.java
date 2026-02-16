class one // parent
{
    public void parent()  // method declaration
    {
        System.out.println("parent");
    }
}
class two extends one //child1
{
    public void child1()

    {
        System.out.println("child1");
    }

}
class three extends one  //child2
{
    public void child2()

    {
        System.out.println(" child2");
    }

}
public class hierchy {
    public static void main(String[] args)
    {
        two obj=new two();
        obj.parent();
        obj.child1();
        three obj1=new three();
        obj1.child2();
        obj1.parent();
    }
}
