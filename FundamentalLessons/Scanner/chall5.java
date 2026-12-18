import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class chall5 {

    public static ArrayList<String> deadParts(String filename, String category) throws IOException {
        File file = new File(filename);
        Scanner scanner = new Scanner(file);
        ArrayList<String> deadList = new ArrayList<String>();

        while (scanner.hasNext()) {
            String name = scanner.next();
            String partCategory = scanner.next();
            boolean works = scanner.nextBoolean();

            if (works) {
                System.out.println(name + " [" + partCategory + "] OK");
            } else {
                System.out.println(name + " [" + partCategory + "] DEAD");
                if (partCategory.equals(category)) {
                    deadList.add(name);
                }
            }
        }

        scanner.close();
        System.out.println(deadList);
        return deadList;
    }
}