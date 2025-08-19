import java.util.Scanner;
public class BankingSystem {
    abstract static class AbstractBank {
        abstract void addCustomer(String name, int accountNumber, double initialBalance);
        abstract void viewCustomers();
        abstract void deleteCustomer(int accountNumber);
        abstract void deposit(int accountNumber, double amount);
        abstract void withdraw(int accountNumber, double amount);
    }
    static class CustomerNode {
        String customerName;
        int accountNumber;
        double balance;
        CustomerNode next;
        CustomerNode prev;
        CustomerNode(String name, int accountNumber, double balance) {
            this.customerName = name;
            this.accountNumber = accountNumber;
            this.balance = balance;
            this.next = null;
            this.prev = null;
        }
    }
    static class DoublyCustomerList extends AbstractBank {
        private CustomerNode head;
        @Override
        void addCustomer(String name, int accountNumber, double initialBalance) {
            CustomerNode newNode = new CustomerNode(name, accountNumber, initialBalance);
            if (head == null) {
                head = newNode;
            } else {
                CustomerNode temp = head;
                while (temp.next != null) {
                    temp = temp.next;
                }
                temp.next = newNode;
                newNode.prev = temp;
            }
            System.out.println("Customer \"" + name + "\" added with Account Number " + accountNumber);
        }
        @Override
        void viewCustomers() {
            if (head == null) {
                System.out.println("No customers found.");
                return;
            }
            CustomerNode temp = head;
            System.out.println("\n--- Customer List ---");
            while (temp != null) {
                System.out.println("[Name: " + temp.customerName + ", Account: " + temp.accountNumber + ", Balance: ₹" + temp.balance + "]");
                temp = temp.next;
            }
        }
        
        @Override
        void deleteCustomer(int accountNumber) {
            if (head == null) {
                System.out.println("No customers to delete.");
                return;
            }
            CustomerNode temp = head;
            while (temp != null && temp.accountNumber != accountNumber) {
                temp = temp.next;
            }
            if (temp == null) {
                System.out.println("Customer not found.");
                return;
            }
            if (temp.prev != null) {
                temp.prev.next = temp.next;
            } else {
                head = temp.next;
            }
            if (temp.next != null) {
                temp.next.prev = temp.prev;
            }
            System.out.println("Customer with Account " + accountNumber + " deleted.");
        }
        @Override
        void deposit(int accountNumber, double amount) {
            CustomerNode temp = head;
            while (temp != null && temp.accountNumber != accountNumber) {
                temp = temp.next;
            }
            if (temp == null) {
                System.out.println("Account not found.");
                return;
            }
            temp.balance += amount;
            System.out.println("₹" + amount + " deposited to Account " + accountNumber + ". New Balance: ₹" + temp.balance);
        }
        @Override
        void withdraw(int accountNumber, double amount) {
            CustomerNode temp = head;
            while (temp != null && temp.accountNumber != accountNumber) {
                temp = temp.next;
            }
            if (temp == null) {
                System.out.println("Account not found.");
                return;
            }
            if (temp.balance < amount) {
                System.out.println("Insufficient balance.");
                return;
            }
            temp.balance -= amount;
            System.out.println("₹" + amount + " withdrawn from Account " + accountNumber + ". New Balance: ₹" + temp.balance);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AbstractBank bank = new DoublyCustomerList();
        
        int choice;
        do {
            System.out.println("\n===== Banking System Menu =====");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Delete Customer");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 
            
            switch (choice) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter account number: ");
                    int accountNumber = sc.nextInt();
                    System.out.print("Enter initial balance: ₹");
                    double balance = sc.nextDouble();
                    bank.addCustomer(name, accountNumber, balance);
                    break;
                case 2:
                    bank.viewCustomers();
                    break;
                case 3:
                    System.out.print("Enter account number to delete: ");
                    int deleteAcc = sc.nextInt();
                    bank.deleteCustomer(deleteAcc);
                    break;
                case 4:
                    System.out.print("Enter account number: ");
                    int depositAcc = sc.nextInt();
                    System.out.print("Enter amount to deposit: ₹");
                    double depositAmt = sc.nextDouble();
                    bank.deposit(depositAcc, depositAmt);
                    break;
                case 5:
                    System.out.print("Enter account number: ");
                    int withdrawAcc = sc.nextInt();
                    System.out.print("Enter amount to withdraw: ₹");
                    double withdrawAmt = sc.nextDouble();
                    bank.withdraw(withdrawAcc, withdrawAmt);
                    break;
                case 6:
                    System.out.println("Exiting Banking System...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);
        
        sc.close();
}
}