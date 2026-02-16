class load
{
    public int area(int s)  // area of square
    {
        return s*s;
    }

    public int area(int l, int b)  // area of length and breadth
    {
    return l * b;
    }
     public double area (double r)   // arae of circle
     {
         return 3.14*r*r;
     }
}
public class Overload
{
    public static void main(String[] args) {
        load obj=new load();
        System.out.println("area of square: "+obj.area(5));
        System.out.println("area of rectangle: "+obj.area(2*6));
        System.out.println("area of circle: "+obj.area(5));
    }
}
