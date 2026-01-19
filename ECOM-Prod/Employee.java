public class Employee implements Comparable<Employee> {
    // instance variables
    //constructors
    //getters and setters
    //toString
    public int CompareTo(Employee e){
        return this.getId() - e.getId();
    }
    
}
//compareto(o1) - Comparable interface method implementation example: java.lang.String class uses this approach and custom class will affect
//compare(o1, o2) - Comparator interface method implementation example: java.util.Collections class uses this approach and custom class will not affect
//Both approaches are used for sorting objects based on different attributes.