class Employee
{
    String Emp_name="chetana";
    String Emp_id="ID1516";
    float Emp_salary=45000;
}
class Department
{
    String Dep_id="ID19982001";
    String Dep_name="chetu";
}
public class Emp {
    public static void main(String[] args) {
        Employee obj=new Employee();
        System.out.println("Emp_name is:"+obj.Emp_name+" "+"Emp_id is:"+obj.Emp_id+" "+" Emp_salary is:"+" obj.Emp_salary");

                Department d1 = new Department();
        System.out.println("Dep_id is :"+"d1.Dep_id"+" "+"Dep_name is:"+"d1.Dep_name");
    }
}
