interface Transactable {

        void credit(double amount);

        boolean debit(double amount);

        boolean transfer(Transactable targetWallet, double amount);
    }


class DigitalWallet implements Transactable {
    private double balance;

    public DigitalWallet(double initialBalance) {
        this.balance = initialBalance;
    }

    public void credit(double amount) {
        balance += amount;
        System.out.println("Credited: " + amount + ", New Balance: " + balance);
    }

    public boolean debit(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Debited: " + amount + ", New Balance: " + balance);
            return true;
        }
        System.out.println("Insufficient balance");
        return false;
    }

    public boolean transfer(Transactable targetWallet, double amount) {
        if (debit(amount)) {
            targetWallet.credit(amount);
            System.out.println("Transferred: " + amount);
            return true;
        }
        return false;
    }
    public double getBalance() {
        return balance;
    }

}

class Main {
    public static void main(String[] args) {

        DigitalWallet wallet1 = new DigitalWallet(1000);
        DigitalWallet wallet2 = new DigitalWallet(500);

        wallet1.credit(200);

        wallet1.debit(300);

        // transfer from wallet1 to wallet2
        wallet1.transfer(wallet2, 400);

        System.out.println("Final Balances");
        System.out.println("Wallet1 Balance: " + wallet1.getBalance());
        System.out.println("Wallet2 Balance: " + wallet2.getBalance());
    }
}

