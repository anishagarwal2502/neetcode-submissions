class Solution {
    public void nextPermutation(int[] nums) {
        if (nums.length == 1)
            return;

        int i = nums.length - 2;
        while (i >= 0) {
            if (nums[i] < nums[i + 1])
                break;
            i--;
        }

        if (i == -1) {
            reverse(nums, 0, nums.length - 1);
            return;
        }

        for (int j = nums.length - 1; j > i; j--) {
            if (nums[j] > nums[i]) {
                swap(nums, i, j);
                reverse(nums, i + 1, nums.length - 1);
                return;
            }
        }
    }

    // Helper to reverse array
    private void reverse(int[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }

    // Helper to swap
    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}