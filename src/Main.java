import java.util.Scanner;

//=================================Account class=============================================
class Account {

    private String id;
    private String name;
    private int balance;

    public Account(String id, String name) {
        setId(id);
        setName(name);
        this.balance = 0;
    }

    public Account(String id, String name, int balance) {
        setId(id);
        setName(name);
        setBalance(balance);
    }

    public void setId(String id) {
        if (id != null && id.length() == 5) {

            this.id = id;
        } else {
            System.out.println("Invalid id");
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public int getBalance() {
        return balance;
    }

    public int credit(int amount) {
        if (amount > 0) {
            balance += amount;

            System.out.println(amount + " credited. New balance is: " + balance);
        } else {
            System.out.println("Invalid credit amount ");
        }
        return balance;
    }

    public int debit(int amount) {
        if (amount <= 0) {
            System.out.println("Invalid debit amount ");
        } else if (amount <= balance) {

            balance -= amount;
            System.out.println(amount + " debited. New balance: " + balance);
        } else {
            System.out.println("Insufficient balance, Current balance is: " + balance);
        }
        return balance;
    }

    public int transferTo(Account account, int amount) {
        if (account == null) {
            System.out.println("There is no account with that number");
            return balance;
        }
        if (account == this) {
            System.out.println("Cannot transfer to the same account ");
            return balance;
        }
        if (amount <= 0) {
            System.out.println("Invalid transfer amount ");
            return balance;
        }
        if (amount > balance) {
            System.out.println("Transfer failed insufficient funds. Current balance is: " + balance);
            return balance;
        }

        this.balance -= amount;
        account.balance += amount;

        System.out.println("Transferred " + amount + " to " + account.getName()
                + ". Your new balance: " + this.balance);
        return this.balance;
    }

    @Override
    public String toString() {
        return "Account[id=" + id + ", name=" + name + ", balance=" + balance + "]";
    }
}




//=================================Account Class=============================================
class Employee {

    private String id;
    private String name;
    private int salary;

    public Employee(String id, String name, int salary) {
        setId(id);
        setName(name);
        setSalary(salary);
    }

    public void setId(String id) {
        if (id != null && id.length() == 5) {
            this.id = id;
        } else {
            System.out.println("Invalid id");
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public int getSalary() {
        return salary;
    }

    public int raiseSalary(int percent) {
        if (percent > 0) {

            salary += salary * percent / 100;

            System.out.println("Salary increased by " + percent + "%. New salary: " + salary);
        } else {
            System.out.println("Invalid percent");
        }
        return salary;
    }

    public String toString() {
        return "Employee[id=" + id + ", name=" + name + ", salary=" + salary + "]";
    }
}


//====================================================================================================================

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account acc1 = new Account("12345", "MainAccount", 10000);
        Account acc2 = new Account("45676", "SubAccount", 5000);
        Account acc3 = new Account("78901", "SalesAccount", 3000);

        Employee emp1 = new Employee("11223", "Nour", 7000);
        Employee emp2 = new Employee("33443", "Ali", 7000);
        Employee emp3 = new Employee("55663", "Nada", 7000);

        int choice;
        do {
            System.out.print("*** Tuwaiq Bank ***\n"
                    + "1. Show all accounts\n"
                    + "2. Credit amount to account\n"
                    + "3. Debit amount from account\n"
                    + "4. Transfer between accounts\n"
                    + "5. Show all employees\n"
                    + "6. Raise employee salary\n"
                    + "0. Exit\n"
                    + "Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println(acc1);
                    System.out.println(acc2);
                    System.out.println(acc3);
                    break;

                case 2:
                    System.out.print("Enter account number (1 for Main, 2 for Sub, 3 for Sales): ");
                    int accountNum = sc.nextInt();

                    System.out.print("Enter amount: ");
                    int amount = sc.nextInt();

                    if (accountNum == 1) acc1.credit(amount);
                    else if (accountNum == 2) acc2.credit(amount);
                    else if (accountNum == 3) acc3.credit(amount);
                    else System.out.println("Invalid account number");

                    break;

                case 3:
                    System.out.print("Enter account number (1 for Main, 2 for Sub, 3 for Sales): ");
                    accountNum = sc.nextInt();

                    System.out.print("Enter amount: ");
                    amount = sc.nextInt();

                    if (accountNum == 1) acc1.debit(amount);
                    else if (accountNum == 2) acc2.debit(amount);
                    else if (accountNum == 3) acc3.debit(amount);
                    else System.out.println("Invalid account number");

                    break;

                case 4:
                    System.out.print("Transfer from account (1 for Main Account, 2 for Sub Account, 3 for Sales Account): ");
                    int from = sc.nextInt();

                    System.out.print("Transfer to account (1 for Main Account, 2 for Sub Account, 3 for Sales Account): ");
                    int to = sc.nextInt();

                    System.out.print("Enter amount: ");
                    amount = sc.nextInt();

                    if (from == 1 && to == 2) acc1.transferTo(acc2, amount);
                    else if (from == 1 && to ==3) acc1.transferTo(acc3, amount);
                    else if (from ==2 && to == 1) acc2.transferTo(acc1, amount);
                    else if (from ==2 && to == 3) acc2.transferTo(acc3, amount);
                    else if (from== 3 && to == 1) acc3.transferTo(acc1, amount);
                    else if (from == 3 && to == 2) acc3.transferTo(acc2, amount);
                    else System.out.println("Invalid choice");

                    break;

                case 5:
                    System.out.println(emp1);
                    System.out.println(emp2);
                    System.out.println(emp3);
                    break;

                case 6:
                    System.out.print("Enter employee number (1-3): ");
                    int eNum = sc.nextInt();

                    System.out.print("Enter raise percent: ");
                    int percent = sc.nextInt();

                    if (eNum == 1) emp1.raiseSalary(percent);
                    else if (eNum == 2) emp2.raiseSalary(percent);
                    else if (eNum == 3) emp3.raiseSalary(percent);
                    else System.out.println("Invalid employee number");

                    break;

                case 0:
                    break;

                default:
                    System.out.println("Invalid option ");
            }
        } while (choice != 0);

    }
}
