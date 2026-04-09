import java.util.Arrays;

public class P6 {

    /**
     * LINEAR SEARCH
     * Used for unsorted bands to find an exact match.
     */
    public static void linearSearch(int[] bands, int threshold) {
        int comparisons = 0;
        boolean found = false;
        for (int band : bands) {
            comparisons++;
            if (band == threshold) {
                found = true;
                break;
            }
        }
        System.out.println("Linear: threshold=" + threshold + " -> " +
                (found ? "found" : "not found") + " (" + comparisons + " comps)");
    }

    /**
     * BINARY SEARCH (Floor and Ceiling)
     * Requirement: Sorted input.
     * Finds insertion point logic for dynamic risk pricing.
     */
    public static void binarySearchRange(int[] bands, int target) {
        int low = 0;
        int high = bands.length - 1;
        int floor = -1;
        int ceiling = -1;
        int comparisons = 0;

        while (low <= high) {
            comparisons++;
            int mid = low + (high - low) / 2;

            if (bands[mid] == target) {
                floor = ceiling = bands[mid];
                break;
            } else if (bands[mid] < target) {
                floor = bands[mid]; // mid is a candidate for floor
                low = mid + 1;
            } else {
                ceiling = bands[mid]; // mid is a candidate for ceiling
                high = mid - 1;
            }
        }

        System.out.println("Binary floor(" + target + "): " + (floor == -1 ? "None" : floor) +
                ", ceiling: " + (ceiling == -1 ? "None" : ceiling) +
                " (" + comparisons + " comps)");
    }

    public static void main(String[] args) {
        // Sample Input
        int[] riskBands = {10, 25, 50, 100};
        int threshold = 30;

        // 1. Linear Search on unsorted/original data
        linearSearch(riskBands, threshold);

        // 2. Binary Search for Floor/Ceiling
        // Note: Array must be sorted (it already is here)
        binarySearchRange(riskBands, threshold);
    }
}