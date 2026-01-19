import com.acc.comparator.*;
import com.acc.entity.Employee;
import com.acc.entity.Product;
import java.util.Arrays;
import java.util.Scanner;

public class ClientClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        boolean flag = true;

        Employee[] employees = null;
        Product[] products = null;

        while (flag) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Enter Employees");
            System.out.println("2. Enter Products");
            System.out.println("3. Sort Employees");
            System.out.println("4. Sort Products");
            System.out.println("5. Display Employees");
            System.out.println("6. Display Products");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                // enter employees
                case 1:
                    System.out.print("Enter number of employees: ");
                    int en = sc.nextInt();
                    employees = new Employee[en];

                    for (int i = 0; i < en; i++) {
                        System.out.println("\nEnter details for Employee " + (i + 1));
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Address: ");
                        String addr = sc.next();
                        System.out.print("Salary: ");
                        double sal = sc.nextDouble();

                        employees[i] = new Employee(id, name, addr, sal);
                    }

                    System.out.println("Employees entered successfully!");
                    break;

                // enter products
                case 2:
                    System.out.print("Enter number of products: ");
                    int pn = sc.nextInt();
                    products = new Product[pn];

                    for (int i = 0; i < pn; i++) {
                        System.out.println("\nEnter details for Product " + (i + 1));
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        System.out.print("Name: ");
                        String name = sc.next();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();

                        products[i] = new Product(id, name, price, qty);
                    }

                    System.out.println("Products entered successfully!");
                    break;

                // sort employees
                case 3:
                    if (employees == null) {
                        System.out.println("No employee data found. Please enter employees first.");
                    } else {
                        System.out.println("\nSort by:");
                        System.out.println("1. ID");
                        System.out.println("2. Name");
                        System.out.print("Enter choice: ");
                        int sortChoice = sc.nextInt();
                        
                        if (sortChoice == 1) {
                            Arrays.sort(employees, new EmployeeIdComparator());
                            System.out.println("Employees sorted by ID!");
                        } else if (sortChoice == 2) {
                            Arrays.sort(employees, new EmployeeNameComparator());
                            System.out.println("Employees sorted by Name!");
                        } else {
                            System.out.println("Invalid choice!");
                        }
                    }
                    break;

                //sort products
                case 4:
                    if (products == null) {
                        System.out.println("No product data found. Please enter products first.");
                    } else {
                        System.out.println("\nSort by:");
                        System.out.println("1. ID");
                        System.out.println("2. Name");
                        System.out.println("3. Price");
                        System.out.print("Enter choice: ");
                        int sortChoice = sc.nextInt();
                        
                        if (sortChoice == 1) {
                            Arrays.sort(products, new ProductIdComparator());
                            System.out.println("Products sorted by ID!");
                        } else if (sortChoice == 2) {
                            Arrays.sort(products, new ProductNameComparator());
                            System.out.println("Products sorted by Name!");
                        } else if (sortChoice == 3) {
                            Arrays.sort(products, new ProductPriceComparator());
                            System.out.println("Products sorted by Price!");
                        } else {
                            System.out.println("Invalid choice!");
                        }
                    }
                    break;

                //display employees
                case 5:
                    if (employees == null) {
                        System.out.println("No employee data found. Please enter employees first.");
                    } else {
                        System.out.println("\n--- Employee List ---");
                        for (Employee e : employees) {
                            System.out.println(
                                    e.getId() + " " +
                                    e.getName() + " " +
                                    e.getAddress() + " " +
                                    e.getSalary());
                        }
                    }
                    break;

                // display products
                case 6:
                    if (products == null) {
                        System.out.println("No product data found. Please enter products first.");
                    } else {
                        System.out.println("\n--- Product List ---");
                        for (Product p : products) {
                            System.out.println(
                                    p.getId() + " " +
                                    p.getName() + " " +
                                    p.getPrice() + " " +
                                    p.getQuantity());
                        }
                    }
                    break;

                case 7:
                    System.out.println("Exiting program.");
                    flag = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
