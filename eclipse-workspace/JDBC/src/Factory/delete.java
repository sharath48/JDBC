package Factory;
import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class delete {
  public static void main(String args[]) throws Exception {
    Connection con = DBConn.getConn();
    Statement stmt = con.createStatement();
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter empid to delete:");
    String empid = sc.nextLine();
    
    int rowsAffected = stmt.executeUpdate("DELETE FROM emp WHERE empid = '" + empid + "'");
    if (rowsAffected > 0) {
      System.out.println("Record deleted successfully.");
    } else {
      System.out.println("Employee ID not found. Delete failed.");
    }
    stmt.close();
    con.close();
    sc.close();
  }
}