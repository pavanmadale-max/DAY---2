package colllections;

import java.util.ArrayList;
import java.util.List;

class Activity {
    String action;   // CREDIT / DEBIT
    double amount;

    Activity(String action, double amount) {
        this.action = action;
        this.amount = amount;
    }
}

class MoneyBag {

    double balance = 0;

    List<Activity> activityList = new ArrayList<>();

    void addMoney(double amount) {
        balance += amount;
        activityList.add(new Activity("CREDIT", amount));
        System.out.println("Credited: " + amount);
    }

    void removeMoney(double amount) {
        if (amount <= balance) {
            balance -= amount;
            activityList.add(new Activity("DEBIT", amount));
            System.out.println("Debited: " + amount);
        } else {
            System.out.println("Debit failed! Not enough balance.");
        }
    }

    void showActivities() {
        System.out.println("\nActivity History:");
        for (Activity a : activityList) {
            System.out.println(a.action + " → " + a.amount);
        }
    }
}

class transactionHistory {
    public static void main(String[] args) {

        MoneyBag bag = new MoneyBag();

        bag.addMoney(500);
        bag.removeMoney(200);
        bag.removeMoney(100);

        bag.showActivities();
    }
}
