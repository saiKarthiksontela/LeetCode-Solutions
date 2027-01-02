class Solution {
    public void nextPermutation(int[] nums) {

        // 1. Find Breaking Point
        int n = nums.length;
        int breakingpoint = -1;
        for(int i = n-2; i >= 0; i--){
            if(nums[i] < nums[i+1]){
                breakingpoint = i;
                break;
            }
        }

        // 2. Edge Case

        if(breakingpoint == -1){
            rev(nums, 0, nums.length-1);
            return;
        }

        // 3. Swap

        for(int i = n-1; i > breakingpoint; i--){
            if(nums[i] > nums[breakingpoint]){
                int temp = nums[breakingpoint];
                nums[breakingpoint] = nums[i];
                nums[i] = temp;
                break;
            }
        }

        //4. reverse

        rev(nums, breakingpoint + 1, nums.length - 1);   
    }

    public void rev(int[] nums, int low, int high){
        while(low < high){
            int temp = nums[low];
            nums[low] = nums[high];
            nums[high] = temp;

            low++;
            high--;
        }
    }
}