class TataStrive {
    String coursename1;
    String batchname1;
    int duration1;

    TataStrive(String coursename, String batchname, int duration) {
        coursename1 = coursename;
        batchname1 = batchname;
        duration1 = duration;
    }

    public void Tsdetails(String address, long phoneno) {
        System.out.println("coursename: " + coursename1);
        System.out.println("batchname: " + batchname1);
        System.out.println("duration: " + duration1);
        System.out.println("Address: " + address);
        System.out.println("phoneno: " +phoneno);
    }
}
public class Assign1 {
    public static void main(String[] args) {
        TataStrive obj = new TataStrive("java full stack","JFS00001",4);
    obj.Tsdetails("anchepalya",99028752);
    }
}

