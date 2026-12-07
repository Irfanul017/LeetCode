class Solution {

    private boolean canDivideWithinThreshold(
        int[] nums, int divisor, int threshold) {

        long total = 0;

        for (int num : nums) {

            total += (long) Math.ceil((double) num / divisor);

            if (total > threshold) {
                return false;
            }
        }

        return true;
    }

    public int smallestDivisor(int[] nums, int threshold) {

        int high = largestElement(nums);

        if (threshold >= sum(nums)) {
            return 1;
        }

        int low = 1;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (canDivideWithinThreshold(nums, mid, threshold)) {
                high = mid;
            }
            else {
                low = mid + 1;
            }
        }

        return low;
    }

    public int largestElement(int[] arr) {

        int largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        return largest;
    }

    public long sum(int[] arr) {

        long total = 0;

        for (int num : arr) {
            total += num;
        }

        return total;
    }
}