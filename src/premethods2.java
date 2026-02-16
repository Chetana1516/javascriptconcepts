class python
{
    public void chetu()
    {
        System.out.println("Hello chetu");
    }
    public int sub(int a, int b)
    {
        return a-b;
    }
}

public class premethods2 {
    public static void main(String[] args) {
        python obj=new python();
        obj.chetu();    //method call
        int r=obj.sub(4,2);
        System.out.println(r);
    }
}

