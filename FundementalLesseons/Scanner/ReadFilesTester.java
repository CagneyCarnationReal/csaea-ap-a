package FundementalLesseons.Scanner;

import java.io.IOException;
import java.util.ArrayList;

public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        ReadFIles.printFirstRecord("grades.txt");
        ReadFIles.printAllLines("grades.txt");
        System.out.println(ReadFIles.fileContains("lorem.txt", "ispum"));
        System.out.println(ReadFIles.fileContains("lorem.txt", "deadlock"));
        System.out.println(ReadFIles.countLines("lorem.txt"));
        System.out.println(ReadFIles.countTokensLongerThan("lorem.txt", 3));
        ReadFIles.printRecords("grades.txt");
       
        ArrayList<Integer> scores = ReadFIles.readScores("grades.txt");

        ReadFIles.scoresAvg(scores);
    
        
        ReadFIles.passing("grades.txt", 85 );
        
        //Challenge 4
        System.out.println();
        ReadFIles.recipetTotal("microcenter_receipt.txt");
        
        //Challenge 5
        
        System.out.println();
        ReadFIles.deadParts("bench_test.txt","motor");
    }
    
}

