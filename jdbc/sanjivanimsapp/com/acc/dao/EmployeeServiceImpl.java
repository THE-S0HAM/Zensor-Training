package jdbc.sanjivanimsapp.com.acc.dao;
import jdbc.sanjivanimsapp.com.acc.service.EmployeeService;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import jdbc.sanjivanimsapp.com.acc.model.Employee;
import jdbc.sanjivanimsapp.com.acc.util.DBConnection;
import java.sql.SQLException;

public class EmployeeServiceImpl implements EmployeeService {
    @Override
    public List<Employee> findAll() {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        List<Employee> empList = new ArrayList<>();
        try {
            con = DBConnection.getConnection();
            pstmt = con.prepareStatement("SELECT * FROM employee");
            rs = pstmt.executeQuery();
            while(rs.next()) {
                empList.add(new Employee(rs.getInt("id"), rs.getInt("age"), rs.getString("first_name"), rs.getString("last_name")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if(rs != null) rs.close();
                if(pstmt != null) pstmt.close();
                if(con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return empList;
    }
    
    @Override
    public Employee find(int id) {
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        Employee emp = null;
        try {
            con = DBConnection.getConnection();
            pstmt = con.prepareStatement("SELECT * FROM employee WHERE id = ?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            if(rs.next()) {
                emp = new Employee(rs.getInt("id"), rs.getInt("age"), rs.getString("first_name"), rs.getString("last_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if(rs != null) rs.close();
                if(pstmt != null) pstmt.close();
                if(con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return emp;
    }
    
    @Override
    public void delete(int id) {
        Connection con = null;
        PreparedStatement pstmt = null;
        try {
            con = DBConnection.getConnection();
            pstmt = con.prepareStatement("DELETE FROM employee WHERE id = ?");
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if(pstmt != null) pstmt.close();
                if(con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public void add(Employee emp) {
        Connection con = null;
        PreparedStatement pstmt = null;
        try {
            con = DBConnection.getConnection();
            pstmt = con.prepareStatement("INSERT INTO employee (id, age, first_name, last_name) VALUES (?, ?, ?, ?)");
            pstmt.setInt(1, emp.getId());
            pstmt.setInt(2, emp.getAge());
            pstmt.setString(3, emp.getFname());
            pstmt.setString(4, emp.getLname());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if(pstmt != null) pstmt.close();
                if(con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
    
    @Override
    public void update(int id, int age) {
        Connection con = null;
        PreparedStatement pstmt = null;
        try {
            con = DBConnection.getConnection();
            pstmt = con.prepareStatement("UPDATE employee SET age = ? WHERE id = ?");
            pstmt.setInt(1, age);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if(pstmt != null) pstmt.close();
                if(con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}