import java.util.Arrays;
import java.util.Random;

public class P4 {

    // Asset class to represent investment data
    static class Asset {
        String ticker;
        double returnRate;
        double volatility;

        public Asset(String ticker, double returnRate, double volatility) {
            this.ticker = ticker;
            this.returnRate = returnRate;
            this.volatility = volatility;
        }

        @Override
        public String toString() {
            return ticker + ":" + (int)returnRate + "%";
        }
    }

    /**
     * MERGE SORT (Ascending)
     * Requirement: Stable sort to preserve order for ties.
     */
    public static void mergeSort(Asset[] assets) {
        if (assets.length < 2) return;
        int mid = assets.length / 2;
        Asset[] left = Arrays.copyOfRange(assets, 0, mid);
        Asset[] right = Arrays.copyOfRange(assets, mid, assets.length);

        mergeSort(left);
        mergeSort(right);
        merge(assets, left, right);
    }

    private static void merge(Asset[] target, Asset[] left, Asset[] right) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            // Stability: <= ensures original order for ties
            if (left[i].returnRate <= right[j].returnRate) {
                target[k++] = left[i++];
            } else {
                target[k++] = right[j++];
            }
        }
        while (i < left.length) target[k++] = left[i++];
        while (j < right.length) target[k++] = right[j++];
    }

    /**
     * QUICK SORT (Descending Return + Ascending Volatility)
     * Feature: Median-of-Three pivot selection for improved performance.
     */
    public static void quickSort(Asset[] assets, int low, int high) {
        // Hybrid Optimization: For very small partitions (e.g., < 10),
        // Insertion Sort could be called here for even better performance.
        if (low < high) {
            int pivotIndex = partition(assets, low, high);
            quickSort(assets, low, pivotIndex - 1);
            quickSort(assets, pivotIndex + 1, high);
        }
    }

    private static int partition(Asset[] assets, int low, int high) {
        // Median-of-Three Pivot Selection
        int mid = low + (high - low) / 2;
        int pivotIdx = selectMedian(assets, low, mid, high);

        // Move pivot to end
        swap(assets, pivotIdx, high);
        Asset pivot = assets[high];

        int i = (low - 1);
        for (int j = low; j < high; j++) {
            // DESC returnRate, if tied, ASC volatility
            if (compareAssets(assets[j], pivot) > 0) {
                i++;
                swap(assets, i, j);
            }
        }
        swap(assets, i + 1, high);
        return i + 1;
    }

    private static int selectMedian(Asset[] a, int low, int mid, int high) {
        if (a[low].returnRate > a[mid].returnRate) swap(a, low, mid);
        if (a[low].returnRate > a[high].returnRate) swap(a, low, high);
        if (a[mid].returnRate > a[high].returnRate) swap(a, mid, high);
        return mid; // Mid is now the median
    }

    private static int compareAssets(Asset a, Asset b) {
        if (a.returnRate != b.returnRate) {
            // Higher return comes first (DESC)
            return Double.compare(a.returnRate, b.returnRate);
        }
        // Lower volatility comes first (ASC) for tied returns
        return Double.compare(b.volatility, a.volatility);
    }

    private static void swap(Asset[] assets, int i, int j) {
        Asset temp = assets[i];
        assets[i] = assets[j];
        assets[j] = temp;
    }

    public static void main(String[] args) {
        // Sample Input
        Asset[] assets = {
                new Asset("AAPL", 12.0, 1.5),
                new Asset("TSLA", 8.0, 3.0),
                new Asset("GOOG", 15.0, 1.2)
        };

        // 1. Merge Sort
        Asset[] mergeData = assets.clone();
        mergeSort(mergeData);
        System.out.println("Merge: " + Arrays.toString(mergeData));

        // 2. Quick Sort
        Asset[] quickData = assets.clone();
        quickSort(quickData, 0, quickData.length - 1);
        System.out.println("Quick (desc): " + Arrays.toString(quickData));
    }
}