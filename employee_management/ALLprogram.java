package org.jsp.employee_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ALLprogram {
	 public static void main(String[] args) {

	        String url = "jdbc:mysql://localhost:3306/employee_management?user=root&password=YOUR_PASSWORD";

	        Connection con = null;
	        PreparedStatement pstmt = null;
	        Statement stmt = null;
	        ResultSet rs = null;

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            con = DriverManager.getConnection(url);

	            stmt = con.createStatement();

	            // OP1 - DISPLAY ALL EMPLOYEES
	            System.out.println("OP1 - ALL EMPLOYEES");

	            rs = stmt.executeQuery("SELECT * FROM employee");

	            while (rs.next()) {
	                System.out.println(
	                    rs.getInt("emp_id") + "\t" +
	                    rs.getString("emp_name") + "\t" +
	                    rs.getString("emp_email") + "\t" +
	                    rs.getDouble("emp_salary")
	                );
	            }

	            rs.close();

	            // OP2 - SALARY GREATER THAN 40000
	            System.out.println("\nOP2 - SALARY GREATER THAN 40000");

	            rs = stmt.executeQuery(
	                "SELECT * FROM employee WHERE emp_salary > 40000"
	            );

	            while (rs.next()) {
	                System.out.println(rs.getString("emp_name"));
	            }

	            rs.close();

	            // OP3 - ASCENDING SALARY
	            System.out.println("\nOP3 - ASCENDING SALARY");

	            rs = stmt.executeQuery(
	                "SELECT * FROM employee ORDER BY emp_salary ASC"
	            );

	            while (rs.next()) {
	                System.out.println(
	                    rs.getString("emp_name") + "\t" +
	                    rs.getDouble("emp_salary")
	                );
	            }

	            rs.close();

	            // OP4 - NAME STARTS WITH S
	            System.out.println("\nOP4 - NAME STARTS WITH S");

	            rs = stmt.executeQuery(
	                "SELECT * FROM employee WHERE emp_name LIKE 'S%'"
	            );

	            while (rs.next()) {
	                System.out.println(rs.getString("emp_name"));
	            }

	            rs.close();

	            // OP5 - SALARY BETWEEN 35000 AND 50000
	            System.out.println("\nOP5 - SALARY BETWEEN 35000 AND 50000");

	            rs = stmt.executeQuery(
	                "SELECT * FROM employee WHERE emp_salary BETWEEN 35000 AND 50000"
	            );

	            while (rs.next()) {
	                System.out.println(rs.getString("emp_name"));
	            }

	            rs.close();

	            // OP6 - MAXIMUM SALARY
	            System.out.println("\nOP6 - MAXIMUM SALARY");

	            rs = stmt.executeQuery(
	                "SELECT MAX(emp_salary) FROM employee"
	            );

	            while (rs.next()) {
	                System.out.println("Maximum Salary: " + rs.getDouble(1));
	            }

	            rs.close();

	            // OP7 - AVERAGE SALARY
	            System.out.println("\nOP7 - AVERAGE SALARY");

	            rs = stmt.executeQuery(
	                "SELECT AVG(emp_salary) FROM employee"
	            );

	            while (rs.next()) {
	                System.out.println("Average Salary: " + rs.getDouble(1));
	            }

	            rs.close();

	            // OP8 - TOTAL EMPLOYEES
	            System.out.println("\nOP8 - TOTAL EMPLOYEES");

	            rs = stmt.executeQuery(
	                "SELECT COUNT(*) FROM employee"
	            );

	            while (rs.next()) {
	                System.out.println("Total Employees: " + rs.getInt(1));
	            }

	            rs.close();

	            // OP9 - JOIN EMPLOYEE AND DEPARTMENT
	            System.out.println("\nOP9 - EMPLOYEE AND DEPARTMENT");

	            rs = stmt.executeQuery(
	                "SELECT e.emp_name, d.dept_name FROM employee e " +
	                "INNER JOIN department d ON e.dept_id = d.dept_id"
	            );

	            while (rs.next()) {
	                System.out.println(
	                    rs.getString("emp_name") + "\t" +
	                    rs.getString("dept_name")
	                );
	            }

	            rs.close();

	            // OP10 - JOIN EMPLOYEE AND SALARY
	            System.out.println("\nOP10 - EMPLOYEE AND SALARY");

	            rs = stmt.executeQuery(
	                "SELECT e.emp_name, s.basic_salary, s.bonus, s.deductions " +
	                "FROM employee e INNER JOIN salary s ON e.emp_id = s.emp_id"
	            );

	            while (rs.next()) {
	                System.out.println(
	                    rs.getString("emp_name") + "\t" +
	                    rs.getDouble("basic_salary") + "\t" +
	                    rs.getDouble("bonus") + "\t" +
	                    rs.getDouble("deductions")
	                );
	            }

	            rs.close();

	            // OP11 - JOIN ALL THREE TABLES
	            System.out.println("\nOP11 - JOIN ALL THREE TABLES");

	            rs = stmt.executeQuery(
	                "SELECT e.emp_name, d.dept_name, s.basic_salary " +
	                "FROM employee e " +
	                "INNER JOIN department d ON e.dept_id = d.dept_id " +
	                "INNER JOIN salary s ON e.emp_id = s.emp_id"
	            );

	            while (rs.next()) {
	                System.out.println(
	                    rs.getString("emp_name") + "\t" +
	                    rs.getString("dept_name") + "\t" +
	                    rs.getDouble("basic_salary")
	                );
	            }

	            rs.close();

	            // OP12 - EMPLOYEES WITH ABOVE AVERAGE SALARY
	            System.out.println("\nOP12 - ABOVE AVERAGE SALARY");

	            rs = stmt.executeQuery(
	                "SELECT * FROM employee WHERE emp_salary > " +
	                "(SELECT AVG(emp_salary) FROM employee)"
	            );

	            while (rs.next()) {
	                System.out.println(rs.getString("emp_name"));
	            }

	            rs.close();

	            // OP13 - HIGHEST SALARY EMPLOYEE
	            System.out.println("\nOP13 - HIGHEST SALARY EMPLOYEE");

	            rs = stmt.executeQuery(
	                "SELECT * FROM employee WHERE emp_salary = " +
	                "(SELECT MAX(emp_salary) FROM employee)"
	            );

	            while (rs.next()) {
	                System.out.println(rs.getString("emp_name"));
	            }

	            rs.close();

	            // OP14 - EMPLOYEES IN IT DEPARTMENT
	            System.out.println("\nOP14 - EMPLOYEES IN IT DEPARTMENT");

	            rs = stmt.executeQuery(
	                "SELECT e.emp_name FROM employee e " +
	                "INNER JOIN department d ON e.dept_id = d.dept_id " +
	                "WHERE d.dept_name = 'IT'"
	            );

	            while (rs.next()) {
	                System.out.println(rs.getString("emp_name"));
	            }

	            rs.close();

	            // OP15 - DENSE RANK
	            System.out.println("\nOP15 - DENSE RANK");

	            rs = stmt.executeQuery(
	                "SELECT emp_name, emp_salary, " +
	                "DENSE_RANK() OVER(ORDER BY emp_salary DESC) AS ranking " +
	                "FROM employee"
	            );

	            while (rs.next()) {
	                System.out.println(
	                    rs.getString("emp_name") + "\t" +
	                    rs.getDouble("emp_salary") + "\t" +
	                    rs.getInt("ranking")
	                );
	            }

	            rs.close();

	            // OP16 - UPDATE EMPLOYEE SALARY
	            System.out.println("\nOP16 - UPDATE EMPLOYEE SALARY");

	            int i = stmt.executeUpdate(
	                "UPDATE employee SET emp_salary = 48000 WHERE emp_id = 102"
	            );

	            System.out.println(i + " record updated");

	        }
	        catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        }
	        finally {

	            try {
	                if (rs != null) {
	                    rs.close();
	                }

	                if (pstmt != null) {
	                    pstmt.close();
	                }

	                if (stmt != null) {
	                    stmt.close();
	                }

	                if (con != null) {
	                    con.close();
	                }

	            }
	            catch (SQLException e) {
	                e.printStackTrace();
	            }
	        }
	    }
}
