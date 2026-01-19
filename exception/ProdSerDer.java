package exception;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class ProdSerDer {

    public static void main(String[] args) throws IOException, ClassNotFoundException {

        Product p = new Product(101, "Laptop", 55000);

        // Serialization
        FileOutputStream fos = new FileOutputStream("product.ser");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(p);
        oos.close();

        // Deserialization
        FileInputStream fis = new FileInputStream("product.ser");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Product p2 = (Product) ois.readObject();
        ois.close();

        System.out.println("Original Object : " + p);
        System.out.println("Deserialized Object : " + p2);
    }
}
