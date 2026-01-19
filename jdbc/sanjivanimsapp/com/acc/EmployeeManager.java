package jdbc.sanjivanimsapp.com.acc;

import java.util.ArrayList;
import java.util.List;
import jdbc.sanjivanimsapp.com.acc.model.Employee;
import jdbc.sanjivanimsapp.com.acc.dao.EmployeeServiceImpl;
import jdbc.sanjivanimsapp.com.acc.service.EmployeeService;

public class EmployeeManager {
    public static void main(String[] args) {
        EmployeeServiceImpl eo = new EmployeeServiceImpl();
        List<Employee> employees = eo.findAll();
        for(Employee employee:employees) {
            System.out.println(employee);
        }
        int searchId = 103;
        System.out.println("Searching for employee with ID: " + searchId);
        Employee emp = eo.find(searchId);
        System.out.println("Found Employee: " + emp);
    }
}
