class Cat1
{
    String name;
    String color;
    Cat1(String name,String color)
    {
        this.name=name;
        this.color=color;
    }
public void kid()

    {
        System.out.println(name+" "+ color);
    }
}
class cat extends Cat1 {
    int age;

    cat(int age, String name, String color) {
        this.age = age;
        super(name, color);
    }
    public void kid1()
    {
        System.out.println(name+" "+color+" "+age);
    }
}

public class Animal
{
    public static void main(String[] args)
    {
        cat obj=new cat(3,"jhanu"," black");
        obj.kid();

    }
}
