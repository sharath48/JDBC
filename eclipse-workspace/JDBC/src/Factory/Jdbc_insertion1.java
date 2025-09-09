package Factory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

class Employee {
    String empid;
    String empname;
    String department;
    double salary;

    public Employee(String empid, String name, String department, double salary) {
        this.empid = empid;
        this.empname = name;
        this.department = department;
        this.salary = salary;
    }
}

public class Jdbc_insertion1{
    public static void main(String[] args) throws Exception {
        Connection con = DBConn.getConn();
        String sql = "INSERT INTO emp (empid, empname, department, salary) VALUES (?, ?, ?, ?)";
        PreparedStatement pstmt = con.prepareStatement(sql);

        // Employee list
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("16", "q", "HR", 500));
        employees.add(new Employee("17", "r", "IT", 600));
        employees.add(new Employee("18", "s", "Finance", 700));

        for (Employee emp : employees) {
            // Check if ID already exists
            PreparedStatement checkStmt = con.prepareStatement("SELECT COUNT(*) FROM emp WHERE empid = ?");
            checkStmt.setString(1, emp.empid);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            int count = rs.getInt(1);
            rs.close();
            checkStmt.close();

            if (count == 0) { // Only add if not exists
                pstmt.setString(1, emp.empid);
                pstmt.setString(2, emp.empname);
                pstmt.setString(3, emp.department);
                pstmt.setDouble(4, emp.salary);
                pstmt.addBatch();
            } else {
                System.out.println(" Employee " + emp.empname + " already exists. Skipping insert.");
            }
        }

        // Execute batch
        int[] results = pstmt.executeBatch();
        for (int i = 0; i < results.length; i++) {
            if (results[i] >= 0)
                System.out.println(" Employee " + employees.get(i).empname + " inserted successfully.");
        }

        pstmt.close();
        con.close();
    }
}