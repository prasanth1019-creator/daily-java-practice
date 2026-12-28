package day01.dsa;

/**
 * Day 1: Two pointers - pair with target sum in a sorted array.
 * Left starts at the smallest, right at the largest. If the sum is
 * too small move left up, if too big move right down. O(n) time, O(1) space.
 */
public class TwoPointerPairSum {
    static boolean hasPair(int[] a, int target) {
        int left = 0;
        int right = a.length - 1;
        while (left < right) {
            int sum = a[left] + a[right];
            if (sum == target) {
                System.out.println(a[left] + " + " + a[right] + " = " + target);
                return true;
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] sorted = {2, 5, 8, 12, 16, 23};
        System.out.println(hasPair(sorted, 20)); // 8 + 12, true
        System.out.println(hasPair(sorted, 100)); // false
    }
}
