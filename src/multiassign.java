class college2
{
    String collage_name;
    String address;
    college2(String collage_name,String address)
    {
      this.collage_name=collage_name;
      this.address=address;
    }
    public void A()
    {
        System.out.println(collage_name+" "+address);
    }
}
class dept extends college2
{
    String Dept_name;
    dept(String Dept_name,String collage_name,String address)
    {
        super(collage_name,address);
        this.Dept_name=Dept_name;
    }
}
class Student extends dept
{
    String stud_name;
    String roll_no;
    Student(String stud_name,String roll_no,String collage_name,String address,String Dept_name)
    {
        super(collage_name,address,Dept_name);
        this.stud_name=stud_name;
        this.roll_no=roll_no;
    }
}
public class multiassign
{
    public static void main(String[] args)
    {
        System.out.println("stud_name:"+" "+"roll_no");


    }
}
