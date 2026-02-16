class java
{
    public void greet() // method declaration
    {
        System.out.println("Hello Developer");
    }
    public int add(int a, int b)
    {
        return a+b;
    }
}

public class premethods1 {
    public static void main(String[] args) {
        java obj=new java();
        obj.greet();    //method call
        int r=obj.add(4,2);
        System.out.println(r);
    }
}
