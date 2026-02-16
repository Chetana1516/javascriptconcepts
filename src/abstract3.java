abstract class demo4
{
    String name;
    demo4(String name) {
        this.name = name;
    }
    abstract void demo();
}
class qwer extends demo4
{
    qwer(String name)
    {
        super(name);
    }
    void demo()
    {
        System.out.println(name);
    }
}
public class abstract3
{
    public static void main(String[] args) {
        qwer obj=new qwer("chetu");
        obj.demo();
    }
}
