import java.io.IOException;

public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        ReadFiles.printFirstRecord("grades.txt");
        ReadFiles.printAllLines("grades.txt");
        System.out.println(ReadFiles.fileContains("grades.txt", "Linus"));
        ReadFiles.countLines("grades.txt");
        ReadFiles.countTokens("grades.txt");
        ReadFiles.countTokens("lorem.txt");
        ReadFiles.topStudent("grades.txt");
    }
}