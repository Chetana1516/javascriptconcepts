abstract class demo2         // abastract class
{
    abstract void display();     // method declaration first we wre putting public but for abstract method v need declare has abstarct
    abstract void show();
    void java()               // normal method if we hve one class name has abstract
    {
        System.out.println("normal methods");
    }
}
class demo1 extends demo2
{
    void display()       // method declaration
    {

    System.out.println("abstract methods");
}
void show()

{
    System.out.println("welcome developer");
}
}
public class abstract1
{
    public static void main(String[] args)
    {
        demo1 obj=new demo1();
        obj.display();
        obj.show();
        obj.java();

    }
}
