package exception;
import java.lang.*;
// demo of marriage exception
public class exceptionDemo extends Exception {
    public static void main(String[] args) {
        int age = 17;
        try {
            if(age < 18) {
                throw new ArithmeticException("Not Eligible for Marriage");
            } else {
                System.out.println("Eligible for Marriage");
            }
        } catch(ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }
    }
    
}


