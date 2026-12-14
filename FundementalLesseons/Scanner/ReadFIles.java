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
    
}
