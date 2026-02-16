class bank {
    public void HDFC(String name, String address) {
        System.out.println("name: " + name);
        System.out.println("address: " + address);
    }

    public void HDFC(String name, int IFS, String Account_no) {
        System.out.println("name: " + name);
        System.out.println("IFS: "+IFS);
        System.out.println("Account_no: " + Account_no);
    }
}

public class bussiness {
    public static void main(String[] args) {
        bank obj = new bank();
        obj.HDFC("chetu", "nagavara");
        obj.HDFC("prema", 1342567, "MC15161998");
    }
}

