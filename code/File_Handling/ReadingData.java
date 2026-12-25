import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadingData{
    public static void main(String[] args) throws FileNotFoundException, IOException{
        try {
            FileInputStream f = new FileInputStream("E:\\Qspiders\\EMPTY FOLDER\\xyz.txt");
            try {
                f.read();
            } catch (IOException i) {
                System.out.println(i);
            }
            System.out.println("File is reading........");
        } catch (FileNotFoundException e) {
            System.out.println("File does not found!");
        }
    }
}

