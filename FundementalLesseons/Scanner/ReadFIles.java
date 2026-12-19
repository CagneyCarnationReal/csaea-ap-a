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
        String best = "";
        int max = Integer.MIN_VALUE; 
        while (s.hasNext()) {
            String name = s.next();
            int score = s.nextInt();
            if (score > max) {
                max = score;
                best = name;            
            }
        }
        s.close();
        return best;

    }

    public static void printRecords(String filename) throws IOException {
        Scanner s = new Scanner(new File(filename));

        while (s.hasNext()) {
            String line = s.nextLine(); // store the whole line as ONE String: "Ada 92"
            String[] parts = line.split(" "); // split at each space {"Ada", "92"}

            String name = parts[0];
            int score = Integer.parseInt(parts[1]); //we need to parse it as an integer
            System.out.println(name + " -> " + (score + 3) + " with curve"); 
        }
        s.close();
    }

    // read the file ONCE into an ArrayList; work with the list after that
    // return an ArrayList of all the scores
    public static ArrayList<Integer> readScores(String filename) throws IOException{

        Scanner s = new Scanner(new File(filename));
        ArrayList<Integer> scores = new ArrayList<>();

        while(s.hasNext()){
            s.next();
            scores.add(s.nextInt());

        }
        s.close();
        System.out.println(scores);
        return scores;

    }

    public static double scoresAvg(ArrayList<Integer> scores)throws IOException {
        int sum = 0;

        for (int score : scores) {
            sum += score;
        }
        System.out.println("Average " + (double) sum / scores.size());
        return (double) sum / scores.size();

    }

    public static ArrayList<String> passing(String filename, int cutoff) throws IOException { 
       
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> passed = new ArrayList<>();
       
        while(s.hasNext()){
            
            String line = s.nextLine(); 
            String[] parts = line.split(" "); 
            String name = parts[0];
            int score = Integer.parseInt(parts[1]);
            
            if (score > cutoff){
                passed.add(name);
            }

        }
        s.close();
        System.out.println(passed);
        return passed;
    }        

    
    //challenge 4
    public static double recipetTotal(String filename) throws IOException{
        Scanner s = new Scanner(new File(filename));
        double total = 0.0;
        
        while (s.hasNext()) {
            String line = s.nextLine();
            String[] parts = line.split(" ");

            
            double price = Double.parseDouble(parts[1]);
            total += price;


            System.out.println(parts[0] + ": " +parts[1]);
        }
        s.close();
        System.out.println("Total: " + total);
        return total;
    }

    //Challenge 5

    public static ArrayList<String> deadParts(String filename, String catagory) throws IOException{
        Scanner s = new Scanner(new File(filename));
        ArrayList<String> brokenCatagory = new ArrayList<>();
        
        while (s.hasNext()){
            
            String line = s.nextLine();
            String[] parts = line.split(" ");
            
            if(Boolean.parseBoolean(parts[2])){
            System.out.println(parts[0] + " [" + catagory + "] OK");
        
            }
            else{
                System.out.println(parts[0]+ " ["   + catagory + "] DEAD");
                if(parts[1].equals(catagory)){
                    brokenCatagory.add(parts[0]);
                }
            }

        }
        s.close();
        System.out.println();
        System.out.println(brokenCatagory);
        return brokenCatagory;
    }




}




