import java.io.IOException;
import java.util.ArrayList;
public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        ReadFiles.printFirstRecord("grades.txt");
        ReadFiles.printAllLines("grades.txt");
        System.out.println(ReadFiles.fileContains("grades.txt", "Linus"));
        ReadFiles.countLines("grades.txt");
        ReadFiles.countTokens("grades.txt");
        ReadFiles.countTokens("lorem.txt");
        ReadFiles.topStudent("grades.txt");
        ReadFiles.printRecords("grades.txt");
        ArrayList<Integer> scores = ReadFiles.readScores("grades.txt");
        ReadFiles.averageScore(scores);
        ReadFiles.passing("grades.txt", 90);

    }
}