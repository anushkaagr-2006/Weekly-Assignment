import java.util.Arrays;

public class P5 {

    static class Log {
        String accountId;
        String transactionId;

        public Log(String accountId, String transactionId) {
            this.accountId = accountId;
            this.transactionId = transactionId;
        }

        @Override
        public String toString() {
            return accountId;
        }
    }

    /**
     * LINEAR SEARCH
     * Time Complexity: O(n)
     * Finds the first occurrence of an ID.
     */
    public static void linearSearch(Log[] logs, String target) {
        int comparisons = 0;
        int index = -1;

        for (int i = 0; i < logs.length; i++) {
            comparisons++;
            if (logs[i].accountId.equals(target)) {
                index = i;
                break;
            }
        }
        System.out.println("Linear first " + target + ": index " + index + " (" + comparisons + " comparisons)");
    }

    /**
     * BINARY SEARCH (Recursive/Iterative)
     * Time Complexity: O(log n)
     * Requirement: Input must be sorted.
     */
    public static void binarySearch(Log[] logs, String target) {
        int low = 0;
        int high = logs.length - 1;
        int comparisons = 0;
        int foundIndex = -1;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;
            int res = target.compareTo(logs[mid].accountId);

            if (res == 0) {
                foundIndex = mid;
                break; // Found an occurrence
            } else if (res > 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (foundIndex != -1) {
            int count = countOccurrences(logs, foundIndex, target);
            System.out.println("Binary " + target + ": index " + foundIndex +
                    " (" + comparisons + " comparisons), count=" + count);
        } else {
            System.out.println("Binary " + target + ": Not found");
        }
    }

    // Helper to handle duplicates in sorted array
    private static int countOccurrences(Log[] logs, int index, String target) {
        int count = 1;
        // Check left
        for (int i = index - 1; i >= 0 && logs[i].accountId.equals(target); i--) count++;
        // Check right
        for (int i = index + 1; i < logs.length && logs[i].accountId.equals(target); i++) count++;
        return count;
    }

    public static void main(String[] args) {
        // Sample Input
        Log[] logs = {
                new Log("accA", "t1"),
                new Log("accB", "t2"),
                new Log("accB", "t3"),
                new Log("accC", "t4")
        };

        // Ensure sorted for Binary Search
        Arrays.sort(logs, (a, b) -> a.accountId.compareTo(b.accountId));

        System.out.println("Sorted logs: " + Arrays.toString(logs));

        // 1. Linear Search Execution
        linearSearch(logs, "accB");

        // 2. Binary Search Execution
        binarySearch(logs, "accB");
    }
}