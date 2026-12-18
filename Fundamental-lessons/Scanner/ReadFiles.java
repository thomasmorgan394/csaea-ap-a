import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;
public class ReadFiles {
public static void printFirstRecord(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));

    String name = s.next();
    int score = s.nextInt();

    System.out.println(name + " scored a " + score);
    s.close();
}

public static void printAllLines(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));

    while (s.hasNextLine()) {
        System.out.println(s.nextLine());
    }

    s.close();
}

/* ===== CHECKPOINT 1: Searching a File =====
 * Write fileContains(String filename, String target) that returns true if target
 * appears as a word anywhere in the file.
 */
public static boolean fileContains(String filename, String target) throws IOException {
    Scanner s = new Scanner(new File(filename));
    boolean found = false;

    while (s.hasNext() && !found) {
        if (s.next().equals(target)) {
            found = true;
        }
    }

    s.close();
    return found;
}

public static int countLines(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));
    int count = 0;

    while (s.hasNextLine()) {
        s.nextLine();
        count++;
    }

    s.close();
    System.out.println(count);
    return count;
}

public static int countTokens(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));
    int count = 0;

    while (s.hasNext()) {
        s.next();
        count++;
    }

    s.close();
    System.out.println(count);
    return count;
}

public static int countTokensLongerThan(String filename, int minLength) throws IOException {
    Scanner s = new Scanner(new File(filename));
    int count = 0;

    while (s.hasNext()) {
        String word = s.next();

        if (word.length() > minLength) {
            count++;
        }
    }

    s.close();
    System.out.println(count);
    return count;
}

/* ===== CHECKPOINT 3: Max Tracking =====
 * Write topStudent(String filename) that returns the NAME of the highest score.
 */
public static String topStudent(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));
    String topStudent = "";
    int maxScore = Integer.MIN_VALUE;

    while (s.hasNext()) {
        String name = s.next();
        int score = s.nextInt();

        if (score > maxScore) {
            maxScore = score;
            topStudent = name;
        }
    }

    s.close();
    System.out.println("Top Student: " + topStudent);
    return topStudent;
}

public static void printRecords(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));

    while (s.hasNextLine()) {
        String line = s.nextLine();
        String[] parts = line.split(" ");
        String name = parts[0];
        int score = Integer.parseInt(parts[1]);

        System.out.println(name + " -> " + (score + 3) + " with curve");
    }

    s.close();
}

public static ArrayList<Integer> readScores(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));
    ArrayList<Integer> scores = new ArrayList<>();

    while (s.hasNext()) {
        s.next();
        scores.add(s.nextInt());
    }

    s.close();
    System.out.println(scores);
    return scores;
}

public static double averageScore(ArrayList<Integer> scores) {
    if (scores.isEmpty()) {
        throw new IllegalArgumentException("The scores list cannot be empty.");
    }

    int sum = 0;

    for (int score : scores) {
        sum += score;
    }

    double average = (double) sum / scores.size();
    System.out.println("Average Score: " + average);
    return average;
}

/* ===== CHECKPOINT 3: File to Filtered List =====
 * Write passing(String filename, int cutoff) that returns a new ArrayList
 * containing every name with a score >= cutoff.
 */
public static ArrayList<String> passing(String filename, int cutoff) throws IOException {
    Scanner s = new Scanner(new File(filename));
    ArrayList<String> passingStudents = new ArrayList<>();

    while (s.hasNext()) {
        String name = s.next();
        int score = s.nextInt();

        if (score >= cutoff) {
            passingStudents.add(name);
        }
    }

    s.close();
    System.out.println("Passing Students: " + passingStudents);
    return passingStudents;
}

public static double receiptTotal(String filename) throws IOException {
    Scanner s = new Scanner(new File(filename));
    double total = 0.0;

    while (s.hasNextLine()) {
        String[] parts = s.nextLine().split(" ");
        String name = parts[0];
        double price = Double.parseDouble(parts[1]);
        int quantity = Integer.parseInt(parts[2]);

        double cost = price * quantity;
        System.out.println(name + " -> " + cost);
        total += cost;
    }
    s.close();
    System.out.println("Prints and returns: " + total);
    return total;
}
    public static ArrayList<String> deadParts(String filename, String category) throws IOException {
    Scanner s = new Scanner(new File(filename));
    ArrayList<String> dead = new ArrayList<String>();
    while (s.hasNext()) {
        String name = s.next();
        String partCategory = s.next();
        boolean works = s.nextBoolean();
        System.out.println(name + " [" + partCategory + "] " + (works ? "OK" : "DEAD"));
    if (partCategory.equals(category) && !works) {dead.add(name);

    }
}

    s.close();
    System.out.println("Prints and returns: " + dead);
    return dead;
}
}