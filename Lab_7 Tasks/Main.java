public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("HBL");

        Client ali = bank.addClient(new Person("Ali", "111", "0300"));
        Client sara = bank.addClient(new Person("Sara", "222", "0321"));

        bank.addAccount("A1", 5000, ali);
        bank.addAccount("A2", 3000, ali);
        bank.addAccount("A3", 8000, sara);

        System.out.println(bank);
        System.out.println(ali);
        System.out.println("Ali total: " + ali.totalAmount());

        ali.deposit(1000, "A1");
        ali.withdraw(500, "A2");

        System.out.println(bank.searchAccount("A3"));
        System.out.println(bank.searchCustomerDetail("222"));

        bank.removeClient("C1");
        System.out.println(bank);
    }
}
