package com.acc.comparator;
import com.acc.entity.Employee;
import java.util.Comparator;

public class EmployeeIdComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee e1, Employee e2) {
        return (int)(e1.getId() - e2.getId());
    }
}
