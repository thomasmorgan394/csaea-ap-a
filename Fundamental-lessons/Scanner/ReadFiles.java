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

        while (s.hasNext()) {
            if (s.next().equals(target)) {
                found = true;
            } 
        }
        s.close();
        System.out.println(found);
        return found;
    }

        // count all the lines. we'll use an accumulator. nextLine() will be needed inside the loop

        public static int countLines(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename));
            int count = 0; 

            while (s.hasNext()) {
                s.nextLine(); // reads the line and moves the cursor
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
                s.next(); // reads one token at a time, and move the cursor.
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
                String token = s.next(); // store the next token here, not just read it.
                if (token.length() > minLength) count++; // check to see if its length is greater than the minLength, then add 1 to count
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
     */
        public static String topStudent(String filename) throws IOException {
            Scanner s = new Scanner(new File(filename)); 
            String topStudent = "";
            int topScore = 0;
            
        }
}