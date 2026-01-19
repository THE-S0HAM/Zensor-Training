package com.acc.comparator;
import com.acc.entity.Employee;
import java.util.Comparator;

public class EmployeeNameComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee e1, Employee e2) {
        return e1.getName().compareTo(e2.getName());// used to compare names of employees
    }
}
