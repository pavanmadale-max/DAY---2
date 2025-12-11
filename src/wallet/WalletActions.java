package wallet;

interface demoWalletActions {
    void credit(double amount);
    boolean debit(double amount);
    boolean transfer(demoWalletActions target, double amount);
}

interface demoAuditable {
    void log(String msg);
}

class demoWallet implements demoWalletActions, demoAuditable {

    private double balance;

    demoWallet(double amount) {
        balance = amount;
    }

    @Override
    public void credit(double amount) {
        balance += amount;
        log("Credited: " + amount);
    }

    @Override
    public boolean debit(double amount) {
        if (amount <= balance) {
            balance -= amount;
            log("Debited: " + amount);
            return true;
        }
        log("Debit failed!");
        return false;
    }

    @Override
    public boolean transfer(demoWalletActions other, double amount) {
        if (debit(amount)) {
            other.credit(amount);
            log("Transferred: " + amount);
            return true;
        }
        return false;
    }

    @Override
    public void log(String msg) {
        System.out.println("[LOG] " + msg);
    }

    double getBalance() {
        return balance;
    }
}

class demoMain {
    public static void main(String[] args) {

        demoWallet w1 = new demoWallet(1000);
        demoWallet w2 = new demoWallet(500);

        w1.credit(200);
        w1.debit(300);
        w1.transfer(w2, 400);

        System.out.println("W1: " + w1.getBalance());
        System.out.println("W2: " + w2.getBalance());
    }
}
