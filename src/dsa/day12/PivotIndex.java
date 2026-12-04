package dsa.day12;

public class PivotIndex {
    public static int pivotIndex(int[] nums) {
        int leftSum = 0;
        int sum = 0;

        // Calculate total sum
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        int rightSum = sum;

        // Find pivot index
        for (int i = 0; i < nums.length; i++) {
            rightSum -= nums[i];

            if (rightSum == leftSum) {
                return i;
            } else {
                leftSum += nums[i];
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {1, 7, 3, 6, 5, 6};

        System.out.println("Pivot Index: " + pivotIndex(nums));
    }
}git commit -m "Solved Find Pivot Index using prefix sums"