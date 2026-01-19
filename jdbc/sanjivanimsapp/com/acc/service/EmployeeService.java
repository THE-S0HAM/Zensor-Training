package jdbc.sanjivanimsapp.com.acc.service;
import java.util.List;
import jdbc.sanjivanimsapp.com.acc.model.Employee;

public interface EmployeeService {
    public List<Employee>findAll();
    public Employee find(int id);
    public void delete(int id);
    public void add(Employee emp);
    public void update(int id, int age);
}
