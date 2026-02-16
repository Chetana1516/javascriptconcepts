class interst
{
    public int A( int p, int r)
    {
        return p*r/100;
    }
    public int A(int p,int r,int t)
    {
        return p*r*t/100;
    }
}

public class methodoverload1
{
 public static void main(String[] args) {
     interst obj = new interst();
     System.out.println(" pt: "+obj.A(5,6) );
     System.out.println(" prt: "+obj.A(7,5,3) );
 }
}
