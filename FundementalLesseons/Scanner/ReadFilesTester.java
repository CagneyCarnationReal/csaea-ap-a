package FundementalLesseons.Scanner;

import java.io.IOException;

public class ReadFilesTester {
    public static void main(String[] args) throws IOException {

        ReadFIles.printFirstRecord("grades.txt");
        ReadFIles.printAllLines("grades.txt");
        System.out.println(ReadFIles.fileContains("lorem.txt", "ispum"));
        System.out.println(ReadFIles.fileContains("lorem.txt", "deadlock"));
        System.out.println(ReadFIles.countLines("lorem.txt"));
        System.out.println(ReadFIles.countTokensLongerThan("lorem.txt", 3));
    }
    
}

