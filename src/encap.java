class encap3
{
    private String name="Chetu";
    private int age=24;
    public String getName()
    {
        return name;
    }
    public int getAge()
    {
        return age;
    }

}

public class encap
{
    public static void main(String[] args)
    {
        encap3 obj=new encap3();
        System.out.println(obj.getName()+" "+obj.getAge());
    }
}
