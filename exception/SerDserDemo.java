package exception;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class SerDserDemo {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        Account acc1 = new Account(
                102,
                40000,
                "aanju Deshmukh",
                1345567890,
                1234
        );

        // Serialization
        FileOutputStream fos = new FileOutputStream("data.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(acc1);
        oos.close();

        // Deserialization
        FileInputStream fis = new FileInputStream("data.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Account acc2 = (Account) ois.readObject();
        ois.close();

        System.out.println("Original Object : " + acc1);
        System.out.println("Deserialized Object : " + acc2);
    }
}
