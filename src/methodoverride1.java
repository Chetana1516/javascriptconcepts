class Phone
{
    public void parent(String name,String model,String storage,String processor)
    {
        System.out.println(name+" "+model+" "+storage+" "+processor);
    }
}
     class moblie extends Phone
{

    public void parent(String name,String model,String storage,String processor)
    {
        System.out.println(name+" "+model+" "+storage+" "+processor);
    }

    public void laptop( String ram, String storage,String processor, String os)
    {
        System.out.println( ram+" "+storage+" "+processor+" "+os);
    }
}

public class methodoverride1
{
    public static void main(String[] args)
    {
        moblie obj=new moblie();
        obj.parent("redmi","iphone17","568gb","octa-core");
        obj.laptop( "4gb","256gb","intel corei3","windows 11");
    }
}
