import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WritingDataExample1 {
    public static void main(String[] args) throws FileNotFoundException, IOException {
        try {
            FileOutputStream f = new FileOutputStream("E:\\Qspiders\\EMPTY FOLDER\\xyz.txt");

            String s1 = "Hello Java !";
            try {
                f.write(s1.getBytes());
            } catch (IOException i) {
                System.out.println(i);
            }
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
    }
}