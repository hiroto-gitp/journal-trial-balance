import java.util.ArrayList;
import java.util.HashMap;

class Account {
    private String name;
    private String category;

    public Account(String name, String category) {
        this.name = name;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }
}

class JournalEntry {
    private String date;
    private Account debit;
    private Account credit;
    private int amount;

    public JournalEntry(String date, Account debit, Account credit, int amount) {
        this.date = date;
        this.debit = debit;
        this.credit = credit;
        this.amount = amount;
    }

    public String getDate() { return date; }
    public Account getDebit() { return debit; }
    public Account getCredit() { return credit; }
    public int getAmount() { return amount; }
}

public class Main {
    public static void main(String[] args) {
        Account cash = new Account("現金", "資産");
        Account sales = new Account("売上", "収益");
        Account ordinaryDeposit = new Account("普通預金", "資産");
        Account timeDeposit = new Account("定期預金", "資産");
        Account receivable = new Account("売掛金", "資産");
        Account payable = new Account("買掛金", "負債");
        Account capital = new Account("資本金", "純資産");
        Account purchase = new Account("仕入", "費用");
        Account travel = new Account("旅費交通費", "費用");
        Account comm = new Account("通信費", "費用");
        Account consumption = new Account("消耗品費", "費用");

        ArrayList<JournalEntry> entries = new ArrayList<>();
        entries.add(new JournalEntry("2026-12-07", cash, sales, 10000));
        entries.add(new JournalEntry("2026-12-07", travel, cash, 500));
        entries.add(new JournalEntry("2026-12-07", comm, cash, 300));

        for (JournalEntry e : entries) {
            System.out.println(e.getDate() + " 借方:" + e.getDebit().getName()
                    + " 貸方:" + e.getCredit().getName() + " " + e.getAmount() + "円");
        }

        HashMap<String, Integer> debitTotals = new HashMap<>();
        for (JournalEntry e : entries) {
            String name = e.getDebit().getName();
            if (debitTotals.containsKey(name)) {
                debitTotals.put(name, debitTotals.get(name) + e.getAmount());
            } else {
                debitTotals.put(name, e.getAmount());
            }
        }

        System.out.println("=== 借方合計 ===");

        for (String key : debitTotals.keySet()) {
            System.out.println(key + ":" + debitTotals.get(key));
        }

        int debitSum = 0;

        for (int v : debitTotals.values()) {
            debitSum += v;
        }

        System.out.println("借方合計:" + debitSum);

        HashMap<String, Integer> creditTotals = new HashMap<>();
        for (JournalEntry e : entries) {
            String name = e.getCredit().getName();
            if (creditTotals.containsKey(name)) {
                creditTotals.put(name, creditTotals.get(name) + e.getAmount());
            } else {
                creditTotals.put(name, e.getAmount());
            }
        }

        System.out.println("=== 貸方合計 ===");

        for (String key : creditTotals.keySet()) {
            System.out.println(key + ":" + creditTotals.get(key));
        }

        int creditSum = 0;

        for (int v : creditTotals.values()) {
            creditSum += v;
        }

        System.out.println("貸方合計:" + creditSum);

        if (debitSum == creditSum) {
            System.out.println("一致しています");
        } else {
            System.out.println("一致していません");
        }
    }
}
