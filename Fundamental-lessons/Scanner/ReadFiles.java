import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.IOException;

public class ReadFiles {

    public static void printFirstRecord(String filename) throws IOException {

        // Scanner s = new Scanner(System.in);
        // System.out.print("Enter a name and a score");

        Scanner s = new Scanner(new File(filename));

        String name = s.next();
        int score = s.nextInt();

        System.out.println(name + " scored a " + score);

        s.close();
    }


    public static void printAllLines(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        // loop over all the lines; 
        while (s.hasNext()) {
            System.out.println(s.nextLine());
            //if i wanted to print all tokens, i'd use s.next()
        }
        s.close();
    }

     /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     * appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */
    public static boolean fileContains(String filename, String target) throws IOException {
        Scanner s = new Scanner(new File(filename));
        boolean found = false;

        while (s.hasNext() && found == false) {
            if(s.next().equals(target)) {
                found = true;

            }
        }
        s.close();
        return found;
    }

    // count all the lines. we'll use an accumulator, nextLine() will be needed inside the loop
    public static int countLines(String filename) throws IOException {

        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while (s.hasNext()) {
            s.nextLine(); //read the line and "moves the cursor" to the next line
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
                s.next(); // reads the token and moves the cursor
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
                String word = s.next(); // store the word. not just read it
                if (word.length() > minLength) {
                    count++;
                }
            }
            s.close();
            System.out.println(count);
            return count;
        }
         /* ===== CHECKPOINT 3: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     * (Why does readScores alone not answer this?)
     */
    public static String topStudent(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));
        String topStudent = "";
        int maxScore = 0;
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
        while (s.hasNext()) {
            String line = s.nextLine(); //store the whole line as ONE string: "Ada 92"
            // split at each space ("Ada", "92")
            String[] parts = line.split(" ");
            String name = parts[0];
            int score = Integer.parseInt(parts[1]);
            System.out.println(name + " -> " + (score + 3) + " with curve");
        }
        s.close();
    }
    // read the file ONCE into an ArrayList; work with the list after that
    // return an arraylist of all the scores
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
    //create helper function to avg the scores in an arraylist
    public static double averageScore(ArrayList<Integer> scores) {
        int sum = 0;
        for (int score : scores) {
            sum += score;
        }
        System.out.println("Average Score: " + (double) sum / scores.size());
        return (double) sum / scores.size();
    }

    /* ===== CHECKPOINT 3: File to Filtered List =====
     * CHALLENGE:
     * Write passing(String filename, int cutoff) that RETURNS A NEW ArrayList containing every
     * name with a score >= cutoff.
     * Example: grades.txt, 90  ->  [Ada, Katherine]
     * Tools:   hasNext(), next(), nextInt(), building a new list with add(obj)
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
}