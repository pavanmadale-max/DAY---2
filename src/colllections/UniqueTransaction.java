package colllections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

class MiniTxn {
    String ref;
    String type;
    double amount;

    MiniTxn(String ref, String type, double amount) {
        this.ref = ref;
        this.type = type;
        this.amount = amount;
    }
}

class Pocket {

    double balance = 0;

    List<MiniTxn> txnList = new ArrayList<>();
    Set<String> uniqueRefs = new HashSet<>();   // stores unique transaction refs

    void addMoney(String ref, double amount) {
        if (uniqueRefs.contains(ref)) {
            System.out.println("Duplicate reference! Transaction ignored.");
            return;
        }

        balance += amount;
        txnList.add(new MiniTxn(ref, "CREDIT", amount));
        uniqueRefs.add(ref);

        System.out.println("Credited: " + amount + " Ref: " + ref);
    }

    void removeMoney(String ref, double amount) {
        if (uniqueRefs.contains(ref)) {
            System.out.println("Duplicate reference! Transaction ignored.");
            return;
        }

        if (amount <= balance) {
            balance -= amount;
            txnList.add(new MiniTxn(ref, "DEBIT", amount));
            uniqueRefs.add(ref);

            System.out.println("Debited: " + amount + " Ref: " + ref);
        } else {
            System.out.println("Debit failed! Not enough balance.");
        }
    }

    void showRefs() {
        System.out.println("\nUnique References:");
        for (String r : uniqueRefs) {
            System.out.println(r);
        }
    }
}

class UniqueTransaction {
    public static void main(String[] args) {

        Pocket wallet = new Pocket();

        wallet.addMoney("TXN1001", 500);
        wallet.removeMoney("TXN1002", 200);

        // duplicate
        wallet.addMoney("TXN1001", 300); // ignored

        wallet.showRefs();
    }
}


