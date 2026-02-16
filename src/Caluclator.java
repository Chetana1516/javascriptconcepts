class Cal {

    public int add(int a, int b)
    {
        return a + b;
    }

    int subtract(int a, int b)
    {
        return a - b;
    }

    int multiply(int a, int b)
    {
        return a * b;
    }

    int divide(int a, int b)
    {
        return a / b;
    }
}

public class Caluclator {
    public static void main(String[] args) {

        Cal obj = new Cal();

        int a = 20, b = 5;

        System.out.println("Addition: " + obj.add(a, b));
        System.out.println("Subtraction: " + obj.subtract(a, b));
        System.out.println("Multiplication: " + obj.multiply(a, b));
        System.out.println("Division: " + obj.divide(a, b));
    }
}
