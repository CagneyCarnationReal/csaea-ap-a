package FundementalLesseons.Scanner;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;

public class ReadFIles {

    public static void printFirstRecord(String filename) throws IOException{

        Scanner s = new Scanner(new File(filename));
       

        String name = s.next();
        int score = s.nextInt();
        
        System.out.println(name + " Scored a "+ score );

        s.close();
    }

    public static void printAllLines(String filename) throws IOException {

        Scanner s = new Scanner(new File(filename));
        
        while (s.hasNext()){
            System.out.println(s.nextLine());//change s.nextLine to s.next to just print tokens
        }
        s.close();
    }

     /* ===== CHECKPOINT 1: Searching a File =====
     * CHALLENGE:
     * Write fileContains(String filename, String target) that returns true if target
     //* appears as a word anywhere in the file.
     * Example: lorem.txt, "dolor"  ->  true      lorem.txt, "cat"  ->  false
     * Tools:   hasNext(), next(), .equals(), boolean flag, close()
     * (Where can you put close() if you return as soon as you find it?)
     */

    
    
    public static boolean fileContains(String filename, String target) throws IOException{

        Scanner s = new Scanner(new File(filename));
        boolean x = false;
        while (s.hasNext()){

            if (s.next().equals(target)) {
                x = true;
            }
        }
        s.close();
        return x;
    }
    
    public static int countLines(String filename) throws IOException{
        
        Scanner s = new Scanner(new File(filename));
        int count = 0;

        while(s.hasNext()){//reads one token at a time and moves the cursor
            s.next();
            count++;
        }

        s.close();
        return count;

    }

    public static int countTokensLongerThan(String filename, int minLength) throws IOException {
        Scanner s = new Scanner(new File(filename));
        int count = 0; 

        while (s.hasNext()) {
            String token = s.next(); 
            if(token.length() > minLength) count++;
        }
        s.close();
        return count;
    }

     /* ===== CHECKPOINT 3: Max Tracking =====
     * CHALLENGE:
     * Write topStudent(String filename) that returns the NAME of the highest score.
     * Example: [Ada 92, Grace 88, Alan 75, Katherine 97]  ->  "Katherine"
     * Tools:   next(), nextInt(), max tracking, a variable to remember the best name
     * (Why does readScores alone not answer this?)
     */

    public static String topStudent(String filename) throws IOException{
        Scanner s = new Scanner(new File(filename));
        int highest = 0;
        String highestName = "null";
        while (s.hasNext()){
            if(s.nextInt() > highest) highest = s.nextInt();
            

        }

    }

}
