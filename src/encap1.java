class encapp
{
    private String name="Chetu";
    private int age=24;
    public void  setName(String name1)
    {
         name=name1;
    }
    public void  setAge(int age1)

    {
        age=age1;
    }
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }

}

public class encap1
{
    public static void main(String[] args)
    {
        encapp obj=new encapp();
        obj.setName("chetana");
        obj.setAge(23);
        System.out.println(obj.getName()+" "+obj.getAge());
    }
}

