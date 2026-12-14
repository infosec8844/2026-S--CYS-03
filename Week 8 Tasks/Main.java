import java.util.ArrayList;
class Person {

    private String Name;
    private String CNIC;
    private String phoneNo;

    public Person() {
        Name = "";
        CNIC = "";
        phoneNo = "";
    }

    public Person(String Name, String CNIC, String phoneNo) {
        this.Name = Name;
        this.CNIC = CNIC;
        this.phoneNo = phoneNo;
    }

    public String getName() {
        return Name;
    }

    public String getCNIC() {
        return CNIC;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public void setCNIC(String CNIC) {
        this.CNIC = CNIC;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    @Override
    public String toString() {
        return "Name: " + Name +
                "\nCNIC: " + CNIC +
                "\nPhone Number: " + phoneNo;
    }
}

//Account class
class Account {

    private String number;
    private float amount;
    private Client ACholder;

    private static int count = 0;

    public Account() {
        count++;
        number = "ACC" + count;
        amount = 0;
        ACholder = null;
    }

    public Account(String number, float amount, Client ACholder) {
        count++;
        this.number = number;
        this.amount = amount;
        this.ACholder = ACholder;
    }

    public String getNumber() {
        return number;
    }

    public float getAmount() {
        return amount;
    }

    public Client getACholder() {
        return ACholder;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public void setACholder(Client ACholder) {
        this.ACholder = ACholder;
    }

    public float withdraw(float amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        }
        else if (amount > this.amount) {
            System.out.println("Insufficient balance.");
        }
        else {
            this.amount -= amount;
            System.out.println("Withdrawal successful.");
        }

        return this.amount;
    }

    public float deposit(float amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
        }
        else {
            this.amount += amount;
            System.out.println("Deposit successful.");
        }

        return this.amount;
    }

    @Override
    public String toString() {
        return "\nAccount Number: " + number +
                "\nBalance: " + amount +
                "\nAccount Holder: " +
                (ACholder != null ? ACholder.getPersonDetails().getName() : "None");
    }
}

// client class
class Client {

    private String Id;
    private Person PersonDetails;
    private ArrayList<Account> AcList;

    private static int count = 0;

    public Client() {
        count++;
        Id = "CL" + count;
        PersonDetails = new Person();
        AcList = new ArrayList<>();
    }

    public Client(Person PersonDetails) {
        count++;
        Id = "CL" + count;
        this.PersonDetails = PersonDetails;
        AcList = new ArrayList<>();
    }

    public String getId() {
        return Id;
    }

    public Person getPersonDetails() {
        return PersonDetails;
    }

    public ArrayList<Account> getAcList() {
        return AcList;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public void setPersonDetails(Person PersonDetails) {
        this.PersonDetails = PersonDetails;
    }

    public void setAcList(ArrayList<Account> AcList) {
        this.AcList = AcList;
    }

    public void addAccount(Account a) {
        if (a != null && !AcList.contains(a)) {
            AcList.add(a);
        }
    }

    public float totalAmount() {

        float total = 0;

        for (Account a : AcList) {
            total += a.getAmount();
        }

        return total;
    }

    public void withdraw(float amount, String accNo) {

        for (Account a : AcList) {

            if (a.getNumber().equals(accNo)) {
                a.withdraw(amount);
                return;
            }
        }

        System.out.println("Account not found.");
    }

    public void deposit(float amount, String accNo) {

        for (Account a : AcList) {

            if (a.getNumber().equals(accNo)) {
                a.deposit(amount);
                return;
            }
        }

        System.out.println("Account not found.");
    }

    @Override
    public String toString() {

        String result = "\nClient ID: " + Id +
                "\nPersonal Details:\n" + PersonDetails +
                "\nAccount Details:";

        for (Account a : AcList) {
            result += "\n" + a.getNumber() +
                    " | Balance: " + a.getAmount();
        }

        result += "\nTotal Amount: " + totalAmount();

        return result;
    }
}


// bank class
class Bank {

    private String name;
    private ArrayList<Client> ClList;
    private ArrayList<Account> AcList;

    public Bank() {
        name = "";
        ClList = new ArrayList<>();
        AcList = new ArrayList<>();
    }

    public Bank(String name) {
        this.name = name;
        ClList = new ArrayList<>();
        AcList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Client> getClList() {
        return ClList;
    }

    public ArrayList<Account> getAcList() {
        return AcList;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setClList(ArrayList<Client> ClList) {
        this.ClList = ClList;
    }

    public void setAcList(ArrayList<Account> AcList) {
        this.AcList = AcList;
    }

    // Add Client
    public Client addClient(Person p) {

        if (p == null) {
            return null;
        }

        Client c = new Client(p);
        ClList.add(c);

        return c;
    }

    // Add Account
    public Account addAccount(String id, float amount, Client c) {

        if (c == null || !ClList.contains(c) || amount < 0) {
            System.out.println("Invalid client or amount.");
            return null;
        }

        for (Account a : AcList) {
            if (a.getNumber().equals(id)) {
                System.out.println("Account number already exists.");
                return null;
            }
        }

        Account a = new Account(id, amount, c);

        AcList.add(a);
        c.addAccount(a);

        return a;
    }

    public Account searchAccount(String id) {

        for (Account a : AcList) {

            if (a.getNumber().equals(id)) {
                return a;
            }
        }

        return null;
    }


    public boolean removeClient(String id) {

        Client clientToRemove = null;

        for (Client c : ClList) {

            if (c.getId().equals(id)) {
                clientToRemove = c;
                break;
            }
        }

        if (clientToRemove == null) {
            return false;
        }

        ArrayList<Account> accountsToRemove = new ArrayList<>();

        for (Account a : AcList) {

            if (a.getACholder() == clientToRemove) {
                accountsToRemove.add(a);
            }
        }

        for (Account a : accountsToRemove) {
            AcList.remove(a);
            clientToRemove.getAcList().remove(a);
        }

        ClList.remove(clientToRemove);

        return true;
    }


    public float totalAmount() {

        float total = 0;

        for (Account a : AcList) {
            total += a.getAmount();
        }

        return total;
    }


    public Client searchCustomerDetail(String CNIC) {

        for (Client c : ClList) {

            if (c.getPersonDetails().getCNIC().equals(CNIC)) {
                return c;
            }
        }

        return null;
    }

    @Override
    public String toString() {

        return "\nBank Name: " + name +
                "\nTotal Clients: " + ClList.size() +
                "\nTotal Accounts: " + AcList.size() +
                "\nTotal Bank Balance: " + totalAmount();
    }
}


// main class
public class Main {

    public static void main(String[] args) {

        // Creating Bank
        Bank bank = new Bank("National Bank");

        // Creating Persons
        Person p1 = new Person(
                "Ali", "3520212345671", "03001234567");

        Person p2 = new Person(
                "Sara", "3520212345672", "03009876543");

        Person p3 = new Person(
                "Ahmed", "3520212345673", "03111234567");

        // Adding Clients
        Client c1 = bank.addClient(p1);
        Client c2 = bank.addClient(p2);
        Client c3 = bank.addClient(p3);

        // Adding Accounts
        Account a1 = bank.addAccount("101", 5000, c1);
        Account a2 = bank.addAccount("102", 8000, c1);
        Account a3 = bank.addAccount("103", 10000, c2);
        Account a4 = bank.addAccount("104", 7000, c3);

        // Display Bank
        System.out.println("BANK DETAILS ");
        System.out.println(bank);

        // Display Clients
        System.out.println("\nCLIENT DETAILS ");
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        // Deposit
        System.out.println("\n DEPOSIT ");
        c1.deposit(2000, "101");

        // Withdraw
        System.out.println("\n WITHDRAW ");
        c1.withdraw(1000, "102");

        // Display Updated Balance
        System.out.println("\nUpdated Client Details:");
        System.out.println(c1);

        // Search Account
        System.out.println("\nSEARCH ACCOUNT ");

        Account searchedAccount = bank.searchAccount("103");

        if (searchedAccount != null) {
            System.out.println(searchedAccount);
        }
        else {
            System.out.println("Account not found.");
        }

        // Search Customer by CNIC
        System.out.println("\nSEARCH CUSTOMER ");

        Client searchedClient =
                bank.searchCustomerDetail("3520212345672");

        if (searchedClient != null) {
            System.out.println(searchedClient);
        }
        else {
            System.out.println("Customer not found.");
        }

        // Total Bank Amount
        System.out.println("\n TOTAL BANK AMOUNT ");
        System.out.println("Total Amount: " + bank.totalAmount());

        // Remove Client
        System.out.println("\n REMOVE CLIENT ");

        boolean removed = bank.removeClient("CL2");

        if (removed) {
            System.out.println("Client removed successfully.");
        }
        else {
            System.out.println("Client not found.");
        }

        // Final Bank Details
        System.out.println("\n FINAL BANK DETAILS ");
        System.out.println(bank);
    }
}
