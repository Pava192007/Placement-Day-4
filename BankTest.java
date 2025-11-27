
class BankAccount {
    double balance = 1000;

    public void showBalance() {
        System.out.println("Balance: " + balance);
    }
}

class Savings extends BankAccount {
    public void savingFeature() {
        System.out.println("Savings Account: Interest applied.");
    }
}

class Current extends BankAccount {
    public void currentFeature() {
        System.out.println("Current Account: Overdraft available.");
    }
}

public class BankTest {
    public static void main(String[] args) {

        BankAccount b1 = new Savings();
        BankAccount b2 = new Current();

        b1.showBalance();
        b2.showBalance();

        System.out.println("\n--- Downcasting ---");

        Savings s = (Savings) b1;
        s.savingFeature();

        Current c = (Current) b2;
        c.currentFeature();
    }
}
