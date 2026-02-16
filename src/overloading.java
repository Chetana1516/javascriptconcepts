class java1
{
    public void add(int a,int b) // within the class the method name is same (add)but different parameters
    {
        System.out.println(a+b);
    }
    public void add(int a,int b,int c)
    {
        System.out.println(a+b+c);
    }
}

public class overloading
{
    public static void main(String[] args)
    {
        java1 obj = new java1();
        obj.add(3,4);
        obj.add(2,4,7);
    }
}
