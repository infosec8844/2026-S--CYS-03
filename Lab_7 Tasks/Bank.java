import java.util.ArrayList;

public class Bank {
    String name;
    ArrayList<Client> clients = new ArrayList<>();
    ArrayList<Account> accounts = new ArrayList<>();

    Bank(String name) {
        this.name = name;
    }

    Client addClient(Person p) {
        Client c = new Client(p);
        clients.add(c);
        return c;
    }

    Account addAccount(String id, float amount, Client c) {
        Account a = new Account(id, amount, c);
        accounts.add(a);   // bank ki list mein
        c.addAccount(a);   // client ki list mein
        return a;
    }

    Account searchAccount(String id) {
        for (Account a : accounts)
            if (a.number.equals(id)) return a;
        return null;
    }

    Client searchCustomerDetail(String CNIC) {
        for (Client c : clients)
            if (c.person.CNIC.equals(CNIC)) return c;
        return null;
    }

    Boolean removeClient(String id) {
        for (Client c : clients) {
            if (c.id.equals(id)) {
                accounts.removeAll(c.accounts);  // uske saray accounts khatam
                clients.remove(c);
                return true;
            }
        }
        return false;
    }

    float totalAmount() {
        float total = 0;
        for (Account a : accounts) total += a.amount;
        return total;
    }

    public String toString() {
        return name + " | Clients: " + clients.size() + " | Accounts: " + accounts.size();
    }
}
