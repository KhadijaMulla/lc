class Solution {
    public void nextPermutation(int[] nums) {

        int i = nums.length - 2;

        // Find pivot
        while(i >= 0 && nums[i] >= nums[i + 1]){
            i--;
        }

        if(i >= 0){
            int j = nums.length - 1;

            // Find element greater than pivot
            while(nums[j] <= nums[i]){
                j--;
            }

            // Swap
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }

        // Reverse after pivot
        int left = i + 1;
        int right = nums.length - 1;

        while(left < right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}
