package Factory;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class update_example {
 public static void main(String args[]) throws Exception {
 Connection con = DBConn.getConn();
 Statement stmt = con.createStatement();
 Scanner sc = new Scanner(System.in);

 System.out.println("enter empid to update");
 String empid = sc.nextLine();

 System.out.println("enter new Salary");
 double newSalary = sc.nextDouble();
 
 int rowsAffected = stmt.executeUpdate("UPDATE emp SET salary=" + newSalary + "where empid = '"+empid + "'");
 if(rowsAffected > 0) {
  System.out.println("record updated successfully");
 }
 else
  System.out.println("employee id not found. update fauled");

 stmt.close();
 con.close();
 sc.close();
 }
}