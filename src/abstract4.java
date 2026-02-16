abstract class ass
{
    String name;
    String color;
    ass(String name,String color)
    {
        this.name=name;
        this.color=color;
    }
    abstract void brid1();

    abstract void brid2(String name,String color,int age);
    void dog(String name,String breed,String color)
    {
        System.out.println(name+" "+breed+" "+color);
    }
}

class abs extends ass
{
    //String name;
    //String color;
    abs(String name,String color)
    {
        super(name,color);
    }
    void brid1()
    {
        System.out.println(name+"\n"+color);
    }


    void brid2(String name,String color,int age)
    {
        System.out.println(name+" "+color+" "+age);
    }

}


public class abstract4
{
    public static void main(String[] args)
    {
        abs obj=new abs("has","black");
        obj.brid1();
        obj.brid2("peigon","black",1);
        obj.dog("pumi", "husky","black");
    }
}