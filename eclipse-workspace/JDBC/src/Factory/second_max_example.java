package Factory;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class second_max_example {
  public static void main(String args[]) throws Exception {
    Connection con = DBConn.getConn();
    
    Statement stmt = con.createStatement();
    String query = "SELECT MAX(salary) AS second_max_salary " + "FROM emp " + "WHERE salary < (SELECT MAX(salary) FROM emp)";
    ResultSet rs = stmt.executeQuery(query);
    if (rs.next()) {
      double secondMax = rs.getDouble("second_max_salary");
      if (rs.wasNull()) {
        System.out.println("No second maximum found (maybe only one row in table).");
      } else {
        System.out.println("Second Maximum Salary = " + secondMax);
      }
    }
    rs.close();
    stmt.close();
    con.close();
  }
}