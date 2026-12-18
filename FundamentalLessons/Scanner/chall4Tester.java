import java.io.IOException;

public class chall4Tester {

    public static void main(String[] args) throws IOException {
        double total = chall4.receiptTotal("microcenter_receipt.txt");

        System.out.println("Returned total: " + total);

        if (total == 454.0) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED: Expected 454.0");
        }
    }
}