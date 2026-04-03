package problem_4;

import java.io.PrintWriter;
import java.util.Date;

public class FileLogger {
    public static void writeLog(String file, String msg){
        PrintWriter w=null;
        try {
            w=new PrintWriter(file);
            w.println(new Date()+" - "+msg);
            throw new RuntimeException("Simulated write error");
        }finally {
            if(w!=null){
                w.close();
                System.out.println("Logger closed");
            }
        }
    }
}
