
package main;

import java.util.Scanner;

import dao.EmployeeDAO;
import model.Employee;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeDAO dao = new EmployeeDAO();

        while (true) {

            System.out.println("\nEMPLOYEE MANAGEMENT SYSTEM");
            System.out.println("1 Add Employee");
            System.out.println("2 View Employees");
            System.out.println("3 Update Salary");
            System.out.println("4 Delete Employee");
            System.out.println("5 Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    Employee emp = new Employee(id, name, salary);

                    dao.addEmployee(emp);

                    break;

                case 2:

                    dao.viewEmployee();

                    break;

                case 3:

                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();

                    System.out.print("Enter New Salary: ");
                    double usal = sc.nextDouble();

                    dao.updateEmployee(uid, usal);

                    break;

                case 4:

                    System.out.print("Enter ID: ");
                    int did = sc.nextInt();

                    dao.deleteEmployee(did);

                    break;

                case 5:

                    System.exit(0);
            }
        }
    }
}
