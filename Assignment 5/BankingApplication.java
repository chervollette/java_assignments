import java.util.*;

// Base Class
class Account {
    protected int accNo;
    protected double balance;

    public Account(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void display() {
        System.out.println("Account No: " + accNo + ", Balance: " + (long) balance);
    }
}

// Savings Account
class SavingsAccount extends Account {

    public SavingsAccount(int accNo, double balance) {
        super(accNo, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= 500) {
            balance -= amount;
        } else {
            System.out.println("Minimum balance of 500 required!");
        }
    }

    @Override
    public void display() {
        System.out.println("Savings Account -> AccNo: " + accNo + ", Balance: " + (long) balance);
    }
}

// Loan Account
class LoanAccount extends Account {

    private double loanAmount;

    public LoanAccount(int accNo, double loanAmount) {
        super(accNo, 0);
        this.loanAmount = loanAmount;
    }

    @Override
    public void deposit(double amount) {
        loanAmount -= amount;
        System.out.println("Loan repaid: " + amount);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Withdraw not allowed in Loan Account!");
    }

    @Override
    public void display() {
        System.out.println("Loan Account -> AccNo: " + accNo + ", Remaining Loan: " + (long) loanAmount);
    }
}

// Customer Class
class Customer {

    int custId;
    String name;
    ArrayList<Account> accounts;

    public Customer(int custId, String name) {
        this.custId = custId;
        this.name = name;
        accounts = new ArrayList<>();
    }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void displayCustomerDetails() {
        System.out.println("\nCustomer ID: " + custId + ", Name: " + name);
        for (Account acc : accounts) {
            acc.display();
        }
    }
}

// Main Class
public class BankingApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== Banking Application =====");
            System.out.println("1. Create Customer");
            System.out.println("2. Create Savings Account");
            System.out.println("3. Create Loan Account");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Check Balance");
            System.out.println("7. Display All Customers");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Customer ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    customers.add(new Customer(id, name));
                    System.out.println("Customer Created!");
                    break;

                case 2:
                    System.out.print("Enter Customer ID: ");
                    id = sc.nextInt();

                    boolean foundCust = false;

                    for (Customer c : customers) {
                        if (c.custId == id) {
                            foundCust = true;

                            System.out.print("Enter Account No: ");
                            int accNo = sc.nextInt();

                            System.out.print("Enter Balance: ");
                            double bal = sc.nextDouble();

                            c.addAccount(new SavingsAccount(accNo, bal));
                            System.out.println("Savings Account Created!");
                        }
                    }

                    if (!foundCust) {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Customer ID: ");
                    id = sc.nextInt();

                    foundCust = false;

                    for (Customer c : customers) {
                        if (c.custId == id) {
                            foundCust = true;

                            System.out.print("Enter Account No: ");
                            int accNo = sc.nextInt();

                            System.out.print("Enter Loan Amount: ");
                            double loan = sc.nextDouble();

                            c.addAccount(new LoanAccount(accNo, loan));
                            System.out.println("Loan Account Created!");
                        }
                    }

                    if (!foundCust) {
                        System.out.println("Customer not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account No: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amt = sc.nextDouble();

                    boolean foundAcc = false;

                    for (Customer c : customers) {
                        for (Account a : c.accounts) {
                            if (a.accNo == accNo) {
                                a.deposit(amt);
                                System.out.println("Amount Deposited!");
                                foundAcc = true;
                            }
                        }
                    }

                    if (!foundAcc) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    amt = sc.nextDouble();

                    foundAcc = false;

                    for (Customer c : customers) {
                        for (Account a : c.accounts) {
                            if (a.accNo == accNo) {
                                a.withdraw(amt);
                                foundAcc = true;
                            }
                        }
                    }

                    if (!foundAcc) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 6:
                    System.out.print("Enter Account No: ");
                    accNo = sc.nextInt();

                    foundAcc = false;

                    for (Customer c : customers) {
                        for (Account a : c.accounts) {
                            if (a.accNo == accNo) {
                                a.display();
                                foundAcc = true;
                            }
                        }
                    }

                    if (!foundAcc) {
                        System.out.println("Account not found!");
                    }
                    break;

                case 7:
                    if (customers.isEmpty()) {
                        System.out.println("No customers found!");
                    } else {
                        for (Customer c : customers) {
                            c.displayCustomerDetails();
                        }
                    }
                    break;

                case 8:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}