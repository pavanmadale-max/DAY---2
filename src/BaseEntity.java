import java.time.LocalDateTime;


abstract class BaseEntity {

    protected int id;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;

    public BaseEntity(int id) {
        this.id = id;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    protected void updateTimestamp() {
        this.updatedAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}


class SimpleWallet extends BaseEntity {

    private double balance;

    public SimpleWallet(int id, double balance) {
        super(id);
        this.balance = balance;
    }

    public void credit(double amount) {
        balance += amount;
        updateTimestamp();
        System.out.println("Credited: " + amount);
    }

    public boolean debit(double amount) {
        if (amount <= balance) {
            balance -= amount;
            updateTimestamp();
            System.out.println("Debited: " + amount);
            return true;
        }
        System.out.println("Debit failed!");
        return false;
    }

    public double getBalance() {
        return balance;
    }
}

class main {
    public static void main(String[] args) {

        SimpleWallet w1 = new SimpleWallet(1, 1000);

        w1.credit(200);
        w1.debit(300);

        System.out.println("Wallet ID: " + w1.getId());
        System.out.println("Created At: " + w1.getCreatedAt());
        System.out.println("Updated At: " + w1.getUpdatedAt());
        System.out.println("Final Balance: " + w1.getBalance());
    }
}
