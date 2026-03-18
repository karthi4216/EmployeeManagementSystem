
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;
import model.Employee;

public class EmployeeDAO {

    public void addEmployee(Employee emp) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "insert into employee values(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, emp.getId());
            ps.setString(2, emp.getName());
            ps.setDouble(3, emp.getSalary());

            ps.executeUpdate();

            System.out.println("Employee Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewEmployee() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "select * from employee";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt(1) + " | "
                        + rs.getString(2) + " | "
                        + rs.getDouble(3));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateEmployee(int id, double salary) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "update employee set salary=? where id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Employee Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "delete from employee where id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Employee Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
