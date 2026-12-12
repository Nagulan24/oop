package module_01_oopfundamentals;

public class main {

    public static void main(String[] args) {

        // 1. CUSTOMER OBJECT CREATION
        
        System.out.println(" CUSTOMER TESTING ");

        Customer c1 = new Customer();
        Customer c2 = new Customer("Arun");
        Customer c3 = new Customer("Ravi", "C102");
        Customer c4 = new Customer(
            "Kumar", "C103", "kumar@gmail.com"
        );
        Customer c5 = new Customer(
            "Ajay", "C104", "ajay@gmail.com", "9876543210"
        );

        c1.displayCustomerDetails();
        c2.displayCustomerDetails();
        c3.displayCustomerDetails();
        c4.displayCustomerDetails();
        c5.displayCustomerDetails();

        // 2. CUSTOMER UPDATE TESTING

        System.out.println("\n CUSTOMER UPDATE TESTING ");

        c5.updateEmail("invalidemail");
        c5.updateEmail("ajay@yahoo.com");

        c5.updatePhoneNo("1234567890");
        c5.updatePhoneNo("8765432109");

        c5.displayCustomerDetails();

        // 3. ACCOUNT OBJECT CREATION

        System.out.println("\n ACCOUNT TESTING ");

        Account a1 = new Account();
        Account a2 = new Account("SB101");
        Account a3 = new Account("SB102", c2);
        Account a4 = new Account("SB103", c3, "Current");
        Account a5 = new Account(
            "SB104", c5, "Savings", 5000.0
        );

        a1.displayAccountDetails();
        a2.displayAccountDetails();
        a3.displayAccountDetails();
        a4.displayAccountDetails();
        a5.displayAccountDetails();

        // 4. DEPOSIT TESTING

        System.out.println("\n DEPOSIT TESTING ");

        a5.deposit(1000.0);
        a5.checkBalance();

        a5.deposit(0.0);
        a5.deposit(-500.0);

        // 5. WITHDRAWAL TESTING

        System.out.println("\n WITHDRAWAL TESTING ");

        a5.withdraw(2000.0);
        a5.checkBalance();

        a5.withdraw(0.0);
        a5.withdraw(-500.0);
        a5.withdraw(10000.0);

        a5.checkBalance();

        // 6. OBJECT REFERENCE TESTING

        System.out.println("\n OBJECT REFERENCE TESTING ");

        Customer customer1 = new Customer("Arun", "C201");

        Customer customer2 = customer1;

        System.out.println(customer1 == customer2);

        customer2.customerName = "Ravi";

        System.out.println("Customer 1 Name: " + customer1.customerName);
        System.out.println("Customer 2 Name: " + customer2.customerName);


        // 7. OBJECT IDENTITY TESTING

        System.out.println("\n OBJECT IDENTITY TESTING ");

        Customer customer3 = new Customer("Kumar", "C202");

        System.out.println(customer1 == customer3);


        // 8. MULTIPLE ACCOUNTS SAME CUSTOMER

        System.out.println("\n CUSTOMER ACCOUNT RELATIONSHIP ");

        Account account1 = new Account("SB201", customer1, "Savings", 5000.0);

        Account account2 = new Account("SB202", customer1, "Current", 10000.0);

        account1.displayAccountDetails();
        account2.displayAccountDetails();

        customer1.customerName = "Ajay";

        account1.displayAccountDetails();
        account2.displayAccountDetails();

    }
}
