import java.util.ArrayList;

public class Client {
    String id;
    Person person;
    ArrayList<Account> accounts = new ArrayList<>();
    static int count = 0;

    Client(Person person) {
        count++;
        id = "C" + count;
        this.person = person;
    }

    void addAccount(Account a) {
        accounts.add(a);
    }

    float totalAmount() {
        float total = 0;
        for (Account a : accounts) total += a.amount;
        return total;
    }

    void withdraw(float amt, String accNo) {
        for (Account a : accounts)
            if (a.number.equals(accNo)) System.out.println("Remaining: " + a.withdraw(amt));
    }

    void deposit(float amt, String accNo) {
        for (Account a : accounts)
            if (a.number.equals(accNo)) System.out.println("Current: " + a.deposit(amt));
    }

    public String toString() {
        String s = id + " | " + person + "\n";
        for (Account a : accounts) s += "   " + a.number + " -> " + a.amount + "\n";
        return s;
    }
}