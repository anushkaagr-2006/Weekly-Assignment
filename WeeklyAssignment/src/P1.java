import java.util.ArrayList;
import java.util.List;

public class P1 {

    // Transaction Model
    static class Transaction {
        String id;
        double fee;
        String timestamp;

        public Transaction(String id, double fee, String timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return id + ":" + fee + (timestamp != null ? "@" + timestamp : "");
        }
    }

    /**
     * BUBBLE SORT (Small Batches <= 100)
     * Primary Logic: Adjacent swaps with early termination.
     */
    public static void bubbleSort(List<Transaction> transactions) {
        int n = transactions.size();
        int swaps = 0;
        int passes = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < n - i - 1; j++) {
                if (transactions.get(j).fee > transactions.get(j + 1).fee) {
                    // Perform Swap
                    Transaction temp = transactions.get(j);
                    transactions.set(j, transactions.get(j + 1));
                    transactions.set(j + 1, temp);
                    swapped = true;
                    swaps++;
                }
            }
            if (!swapped) break; // Early termination if already sorted
        }
        System.out.println("BubbleSort (fees): " + transactions + " // " + passes + " passes, " + swaps + " swaps");
    }

    /**
     * INSERTION SORT (Medium Batches 100-1,000)
     * Primary Logic: Building sorted subarray with multi-level criteria (Fee + Timestamp).
     */
    public static void insertionSort(List<Transaction> transactions) {
        int n = transactions.size();
        for (int i = 1; i < n; i++) {
            Transaction key = transactions.get(i);
            int j = i - 1;

            // Stable check: Compare fees first, then timestamps
            while (j >= 0 && compareForInsertion(transactions.get(j), key) > 0) {
                transactions.set(j + 1, transactions.get(j));
                j = j - 1;
            }
            transactions.set(j + 1, key);
        }
        System.out.println("InsertionSort (fee+ts): " + transactions);
    }

    private static int compareForInsertion(Transaction a, Transaction b) {
        if (a.fee != b.fee) {
            return Double.compare(a.fee, b.fee);
        }
        return a.timestamp.compareTo(b.timestamp);
    }

    /**
     * COMPLIANCE: Flag high-fee outliers (> $50)
     */
    public static void checkOutliers(List<Transaction> transactions) {
        List<String> outliers = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.fee > 50.0) {
                outliers.add(t.id);
            }
        }
        System.out.print("High-fee outliers: ");
        System.out.println(outliers.isEmpty() ? "none" : String.join(", ", outliers));
    }

    public static void main(String[] args) {
        // Sample Data Initialization
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        // Running Bubble Sort Output
        bubbleSort(new ArrayList<>(transactions));

        // Running Insertion Sort Output
        insertionSort(new ArrayList<>(transactions));

        // Running Outlier Output
        checkOutliers(transactions);
    }
}