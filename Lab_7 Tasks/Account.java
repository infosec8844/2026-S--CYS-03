public class Account {
    String number;
    float amount;
    Client holder;
    static int count = 0;

    Account(String number, float amount, Client holder) {
        this.number = number;
        this.amount = amount;
        this.holder = holder;
        count++;
    }

    float withdraw(float amt) {
        if (amt <= amount) amount -= amt;
        else System.out.println("Paisay kam hain!");
        return amount;
    }

    float deposit(float amt) {
        amount += amt;
        return amount;
    }

    public String toString() {
        return number + " | " + amount + " | " + holder.person.name;
    }
}