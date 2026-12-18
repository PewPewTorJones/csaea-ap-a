import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class chall4 {

    public static double receiptTotal(String filename) throws IOException {
        File file = new File(filename);
        Scanner scanner = new Scanner(file);
        double total = 0.0;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            String[] pieces = line.split(" ");

            String name = pieces[0];
            double price = Double.parseDouble(pieces[1]);
            int quantity = Integer.parseInt(pieces[2]);

            double cost = price * quantity;
            System.out.println(name + ": " + cost);
            total = total + cost;
        }

        scanner.close();
        System.out.println(total);
        return total;
    }
}
