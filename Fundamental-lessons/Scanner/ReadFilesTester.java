import java.io.IOException;
import java.util.ArrayList;

public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        ReadFiles.printFirstRecord("grades.txt");
        ReadFiles.printAllLines("grades.txt");
        ReadFiles.fileContains("lorem.txt", "cat");

        ReadFiles.countLines("grades.txt");
         ReadFiles.countTokens("lorem.txt");
        ReadFiles.countTokensLongerThan("lorem.txt", 3);

        ReadFiles.printRecords("grades.txt");

        ArrayList<Integer> scores = ReadFiles.readScores("grades.txt");
        System.out.println(ReadFiles.averageScore(scores));


    }

  


}