package exception;
import java.io.FileInputStream;
import java.io.IOException;
public class ReadFile {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("demo.txt");
        System.out.println("File opened successfully");
        int ch;
        while((ch = fis.read()) != -1) {
            System.out.print((char)ch);
        }
        fis.close();
    }
    
}
