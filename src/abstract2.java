abstract class demo3
{
    abstract void person(String name,int age);
}
class asdf extends demo3
{
    void person(String name,int age)
    {
        System.out.println(name+" "+age);
    }

}
public class abstract2
{
    public static void main(String[] args)
    {
        asdf obj=new asdf();
        obj.person("chetu",24);

    }
}
