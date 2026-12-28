package day01.dsa;

/**
 * Day 1: Binary search on a sorted array.
 * Each step halves the search space, so time is O(log n).
 * Use mid = low + (high - low) / 2 to avoid int overflow.
 */
public class BinarySearchPractice {
    static int search(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] == target) {
                return mid;
            } else if (a[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1; // not found
    }

    public static void main(String[] args) {
        int[] sorted = {3, 7, 11, 18, 25, 40, 56};
        System.out.println("Index of 25: " + search(sorted, 25)); // 4
        System.out.println("Index of 99: " + search(sorted, 99)); // -1
    }
}
