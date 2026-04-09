import java.util.Arrays;

public class P3 {

    // Trade model representing volume and ID
    static class Trade {
        String id;
        int volume;

        public Trade(String id, int volume) {
            this.id = id;
            this.volume = volume;
        }

        @Override
        public String toString() {
            return id + ":" + volume;
        }
    }

    /**
     * MERGE SORT (Ascending)
     * Guaranteed O(n log n) and Stable. Ideal for large datasets.
     */
    public static void mergeSort(Trade[] trades) {
        if (trades.length < 2) return;
        int mid = trades.length / 2;
        Trade[] left = Arrays.copyOfRange(trades, 0, mid);
        Trade[] right = Arrays.copyOfRange(trades, mid, trades.length);

        mergeSort(left);
        mergeSort(right);
        merge(trades, left, right);
    }

    private static void merge(Trade[] target, Trade[] left, Trade[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i].volume <= right[j].volume) { // <= ensures stability
                target[k++] = left[i++];
            } else {
                target[k++] = right[j++];
            }
        }
        while (i < left.length) target[k++] = left[i++];
        while (j < right.length) target[k++] = right[j++];
    }

    /**
     * QUICK SORT (Descending)
     * Average O(n log n), In-place.
     */
    public static void quickSort(Trade[] trades, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(trades, low, high);
            quickSort(trades, low, pivotIndex - 1);
            quickSort(trades, pivotIndex + 1, high);
        }
    }

    private static int partition(Trade[] trades, int low, int high) {
        // Using high element as pivot
        int pivot = trades[high].volume;
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            // Compare for Descending Order
            if (trades[j].volume >= pivot) {
                i++;
                Trade temp = trades[i];
                trades[i] = trades[j];
                trades[j] = temp;
            }
        }
        Trade temp = trades[i + 1];
        trades[i + 1] = trades[high];
        trades[high] = temp;
        return i + 1;
    }

    /**
     * MERGING TWO SORTED LISTS
     */
    public static Trade[] mergeTwoSessions(Trade[] session1, Trade[] session2) {
        Trade[] combined = new Trade[session1.length + session2.length];
        int i = 0, j = 0, k = 0;
        while (i < session1.length && j < session2.length) {
            if (session1[i].volume <= session2[j].volume) combined[k++] = session1[i++];
            else combined[k++] = session2[j++];
        }
        while (i < session1.length) combined[k++] = session1[i++];
        while (j < session2.length) combined[k++] = session2[j++];
        return combined;
    }

    public static void main(String[] args) {
        // Sample Input
        Trade[] trades = {
                new Trade("trade3", 500),
                new Trade("trade1", 100),
                new Trade("trade2", 300)
        };

        // 1. Merge Sort (Ascending)
        Trade[] mergeData = trades.clone();
        mergeSort(mergeData);
        System.out.println("MergeSort: " + Arrays.toString(mergeData));

        // 2. Quick Sort (Descending)
        Trade[] quickData = trades.clone();
        quickSort(quickData, 0, quickData.length - 1);
        System.out.println("QuickSort (desc): " + Arrays.toString(quickData));

        // 3. Merged Sessions and Total Volume
        Trade[] morning = {new Trade("m1", 200), new Trade("m2", 400)};
        Trade[] afternoon = {new Trade("a1", 300)};

        // Ensure inputs are sorted before merging sessions
        mergeSort(morning);
        mergeSort(afternoon);
        Trade[] totalTrades = mergeTwoSessions(morning, afternoon);

        int totalVolume = 0;
        for (Trade t : trades) totalVolume += t.volume;

        System.out.println("Merged morning+afternoon total volume: " + totalVolume);
    }
}