import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;

public class WritingDataExample2 {
    public static void main(String[] args) throws FileNotFoundException {
        try {
            FileOutputStream f = new FileOutputStream("E:\\Qspiders\\EMPTY FOLDER\\lmn.txt");

            // PrintWriter is class.
            PrintWriter p = new PrintWriter(f);
            p.println("HI");
            p.println("Welcome to java");
            p.println(100);
            p.println('A');

            p.flush();

            System.out.println("Data is written successfully.........");

        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
    }
}
