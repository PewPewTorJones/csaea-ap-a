import java.io.IOException;
import java.util.ArrayList;

public class chall5Tester {

    public static void main(String[] args) throws IOException {
        ArrayList<String> result = chall5.deadParts("bench_test.txt", "motor");

        System.out.println("Returned list: " + result);

        if (result.size() == 2 && result.get(0).equals("vibration_motor") && result.get(1).equals("solenoid")) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED: Expected vibration_motor, solenoid");
        }
    }
}