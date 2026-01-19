package jdbc.sanjivanimsapp.com.acc.model;

public class Employee {
    int id;
    int age;
    String fname;
    String lname;

    public Employee(){}
    public Employee(int id, int age, String fname, String lname) {
        this.id = id;
        this.age = age;
        this.fname = fname;
        this.lname = lname;
    }
    public int getId() {
        return id;
    }
    public int getAge() {
        return age;
    }
    public String getFname() {
        return fname;
    }
    public String getLname() {
        return lname;
    }
    public int setId(int id) {
        return this.id = id;
    }
    
    @Override
    public String toString() {
        return "Employee{id=" + id + ", age=" + age + ", fname='" + fname + "', lname='" + lname + "'}";
    }
    
    
}
