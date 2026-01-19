public class Employee implements Comparable<Employee> {
    private int id;
    private String name;
    private double salary;
    
    public Employee() {}
    
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    
    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', salary=" + salary + "}";
    }
    
    @Override
    public int compareTo(Employee e) {
        return this.getId() - e.getId();
    }
}
//compareto(o1) - Comparable interface method implementation example: java.lang.String class uses this approach and custom class will affect
//compare(o1, o2) - Comparator interface method implementation example: java.util.Collections class uses this approach and custom class will not affect
//Both approaches are used for sorting objects based on different attributes.