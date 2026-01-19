package exception;

import java.io.Serializable;

public class Account implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    double balance;
    String name;
    int atmnumber;
    int pin;

    public Account() {}

    public Account(int id, double balance, String name, int atmnumber, int pin) {
        this.id = id;
        this.balance = balance;
        this.name = name;
        this.atmnumber = atmnumber;
        this.pin = pin;
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public int getAtmnumber() {
        return atmnumber;
    }

    public int getPin() {
        return pin;
    }

    // ⭐ IMPORTANT FIX
    @Override
    public String toString() {
        return "Account [id=" + id +
               ", balance=" + balance +
               ", name=" + name +
               ", atmnumber=" + atmnumber +
               ", pin=" + pin + "]";
    }
}
