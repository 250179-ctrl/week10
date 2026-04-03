package problem_3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.Scanner;

public class StudentFileReader {
    static void main() {
        File file=new File("students.txt");
        int count=0;
        try(Scanner scanner=new Scanner(file)){
            System.out.printf("%-12s %-5s %-20s\n","Name","GPA","Major");
            while (scanner.hasNextLine()){
                String str=scanner.nextLine();
                System.out.println(str);
                count++;
            }
            System.out.println("Total students: "+ count);
        }catch (FileNotFoundException e){
            System.out.println("File not found");
        }
    }
}
