interface WalletActions {
    void credit(double amount);
    boolean debit(double amount);
    boolean transfer(WalletActions target, double amount);
}

interface Auditable {
    void log(String msg);
}

class Wallet implements WalletActions {

    private double balance;
    private Auditable auditor;

    public Wallet(double balance, Auditable auditor) {
        this.balance = balance;
        this.auditor = auditor;
    }

    public void credit(double amount) {
        balance += amount;
        auditor.log("Credited: " + amount);
    }

    public boolean debit(double amount) {
        if (amount <= balance) {
            balance -= amount;
            auditor.log("Debited: " + amount);
            return true;
        }
        auditor.log("Debit failed!");
        return false;
    }

    public boolean transfer(WalletActions target, double amount) {
        if (debit(amount)) {
            target.credit(amount);
            auditor.log("Transferred: " + amount);
            return true;
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }
}

class SimpleLogger implements Auditable {
    public void log(String msg) {
        System.out.println("[LOG] " + msg);
    }
}

class App {
    public static void main(String[] args) {

        SimpleLogger logger = new SimpleLogger();

        Wallet w1 = new Wallet(1000, logger);
        Wallet w2 = new Wallet(500, logger);

        w1.credit(200);
        w1.debit(300);
        w1.transfer(w2, 400);

        System.out.println("Wallet1: " + w1.getBalance());
        System.out.println("Wallet2: " + w2.getBalance());
    }
}
