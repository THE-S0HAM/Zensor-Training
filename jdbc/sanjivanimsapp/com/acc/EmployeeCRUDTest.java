package jdbc.sanjivanimsapp.com.acc;

import jdbc.sanjivanimsapp.com.acc.dao.EmployeeServiceImpl;
import jdbc.sanjivanimsapp.com.acc.model.Employee;
import java.util.List;

public class EmployeeCRUDTest {
    public static void main(String[] args) {
        EmployeeServiceImpl service = new EmployeeServiceImpl();
        
        System.out.println("=== CRUD Operations Test ===\n");
        
        // 1. READ - Find All
        System.out.println("1. All Employees:");
        List<Employee> employees = service.findAll();
        for(Employee emp : employees) {
            System.out.println(emp);
        }
        
        // 2. CREATE - Add new employee
        System.out.println("\n2. Adding new employee (ID: 105):");
        Employee newEmp = new Employee(105, 26, "Rahul", "Patel");
        service.add(newEmp);
        System.out.println("Employee added successfully");
        
        // 3. READ - Find specific employee
        System.out.println("\n3. Finding employee with ID 105:");
        Employee found = service.find(105);
        System.out.println(found != null ? found : "Employee not found");
        
        // 4. UPDATE - Update employee age
        System.out.println("\n4. Updating employee ID 105 age to 30:");
        service.update(105, 30);
        Employee updated = service.find(105);
        System.out.println("Updated: " + updated);
        
        // 5. DELETE - Delete employee
        System.out.println("\n5. Deleting employee ID 105:");
        service.delete(105);
        Employee deleted = service.find(105);
        System.out.println(deleted == null ? "Employee deleted successfully" : "Delete failed");
        
        // 6. Final list
        System.out.println("\n6. Final employee list:");
        employees = service.findAll();
        for(Employee emp : employees) {
            System.out.println(emp);
        }
    }
}