package Assignment13;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class FileReaderExample1 {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        try {
            FileReader f = new FileReader("E:\\Qspiders\\EMPTY FOLDER\\lmn.txt");
            try {
                int data = f.read();
                while (data != -1) {
                    System.out.print((char) data);
                    data = f.read();
                }
            } catch (IOException e) {
                System.out.println(e);
            }
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
    }
}
