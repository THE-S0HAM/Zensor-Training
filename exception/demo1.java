package exception;

import java.io.DataInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class demo1 {
    public static void main(String[] args) throws IOException {
        DataInputStream dis = new DataInputStream(System.in);
        FileOutputStream fis = new FileOutputStream("demo.txt");
        System.out.println("Enter data to write into file: ");
        int ch;
        while((ch = dis.read()) != -1) {
            fis.write(ch);
        }
        fis.close();
        dis.close();
        
    }
}
