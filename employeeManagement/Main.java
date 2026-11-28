import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        EmployeeDAO dao=new EmployeeDAO();
        EmployeeService service=new EmployeeService();

        System.out.println("========== EMPLOYEE MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee Details");
        System.out.println("5. Update Employee Salary");
        System.out.println("6. Delete Employee");
        System.out.println("7. Display Employees by Department");
        System.out.println("8. Display Highest Paid Employee");
        System.out.println("9. Display Average Salary");
        System.out.println("10. Exit");

        System.out.print("Enter Your Choice: ");

        int choice=sc.nextInt();

        try{
            switch(choice){

                case 1:
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name=sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept=sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary=sc.nextDouble();

                    dao.addEmployee(new Employee(0,name,dept,salary));
                    break;

                case 2:
                    service.viewAllEmployees();
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    service.searchEmployee(sc.nextLong());
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    long id=sc.nextLong();
                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    name=sc.nextLine();

                    System.out.print("Enter New Department: ");
                    dept=sc.nextLine();

                    dao.updateEmployee(id,name,dept);
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    id=sc.nextLong();

                    System.out.print("Enter Salary: ");
                    salary=sc.nextDouble();

                    dao.updateSalary(id,salary);
                    break;

                case 6:
                    System.out.print("Enter ID: ");
                    dao.deleteEmployee(sc.nextLong());
                    break;

                case 7:
                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    service.displayDepartment(sc.nextLine());
                    break;

                case 8:
                    service.highestSalary();
                    break;

                case 9:
                    service.averageSalary();
                    break;

                case 10:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
        catch(Exception e){
            System.out.println(e);
        }

        sc.close();
    }
}