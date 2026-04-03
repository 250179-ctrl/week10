package problem_3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class StudentFileWriter {
    static void main() {
        File file=new File("students.txt");
        if(file.exists()){
            System.out.println("file already exist");
        }
        try(FileWriter writer=new FileWriter(file)) {

            writer.write("Ali Karimov 3.85 ComputerScience");
            System.out.println("Successful");

        }catch (IOException e) {
            System.out.println("Error");
            }

    }
}
