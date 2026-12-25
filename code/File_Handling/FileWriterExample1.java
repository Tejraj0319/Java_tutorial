package Assignment13;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class FileWriterExample1 {
    public static void main(String[] args) throws IOException {

        try {
            FileWriter f = new FileWriter("E:\\Qspiders\\EMPTY FOLDER\\lmn.txt");

            PrintWriter p = new PrintWriter(f);

            p.println("THIS IS JAVA");
            p.println("Welcome to java");
            p.println(222001);
            p.println('R');

            p.flush();
            p.close();

            System.out.println("Data written successfully!");

        } catch (IOException e) {
            System.out.println(e);
        }
    }
}