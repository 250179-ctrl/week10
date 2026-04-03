package problem_4;

import static problem_4.FileLogger.writeLog;

public class Main {
    static void main() {
        try {
            writeLog("log.txt","Hello");
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }
    }


}
