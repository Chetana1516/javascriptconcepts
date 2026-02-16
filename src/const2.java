class person1 {
    String name1; //- instance variables of the class

    int age1;   //- instance variables


    person1(String name, int age) {
        name1=name; //- parameters passed to the constructor.

        age1=age; // parameters passed to the constructor.
    }

    public void details()

    {
    System.out.println(name1+" "+age1);
    }
}
public class const2 {
    public static void main(String[] args) {
        person1 obj = new person1("chetu", 25);
        obj.details();
    }
}

