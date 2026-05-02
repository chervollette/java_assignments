import java.util.*;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Employee Menu =====");
            System.out.println("1. Add Full Time Employee");
            System.out.println("2. Add Contract Employee");
            System.out.println("3. Add Manager");
            System.out.println("4. Display All Employees");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter PAN: ");
                    String pan = sc.nextLine();

                    System.out.print("Enter Joining Date: ");
                    String date = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String des = sc.nextLine();

                    System.out.print("Enter Emp ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Base Salary: ");
                    double base = sc.nextDouble();

                    System.out.print("Enter Performance Bonus: ");
                    double bonus = sc.nextDouble();

                    employees.add(new FullTimeEmployee(name, pan, date, des, id, base, bonus));
                    break;

                case 2:
                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter PAN: ");
                    pan = sc.nextLine();

                    System.out.print("Enter Joining Date: ");
                    date = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    des = sc.nextLine();

                    System.out.print("Enter Emp ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter No. of Hours: ");
                    int hrs = sc.nextInt();

                    System.out.print("Enter Hourly Rate: ");
                    double rate = sc.nextDouble();

                    employees.add(new ContractEmployee(name, pan, date, des, id, hrs, rate));
                    break;

                case 3:
                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter PAN: ");
                    pan = sc.nextLine();

                    System.out.print("Enter Joining Date: ");
                    date = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    des = sc.nextLine();

                    System.out.print("Enter Emp ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Base Salary: ");
                    base = sc.nextDouble();

                    System.out.print("Enter Performance Bonus: ");
                    bonus = sc.nextDouble();

                    System.out.print("Enter TA: ");
                    double ta = sc.nextDouble();

                    System.out.print("Enter Education Allowance: ");
                    double edu = sc.nextDouble();

                    employees.add(new Manager(name, pan, date, des, id, base, bonus, ta, edu));
                    break;

                case 4:
                    for (Employee e : employees) {
                        e.display();
                        System.out.println("CTC: " + e.calcCTC());
                        System.out.println("------------------------");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}