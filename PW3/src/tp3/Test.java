package tp3;

public class Test {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("dida", 1000);

        acc.deposit(500);
        acc.withdraw(300);

        acc.setOwnerName("ikram");

        System.out.println(acc);
    }
}