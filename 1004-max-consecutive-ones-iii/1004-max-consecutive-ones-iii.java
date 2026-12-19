class Solution {
    public int longestOnes(int[] nums, int k) {
            int left = 0, max = 0, zeroes = 0;
            for(int right = 0; right < nums.length; right++){
                    if(nums[right] == 0)
                        zeroes++;

                    while(zeroes > k){
                        if(nums[left] == 0)
                            zeroes--;
                        left++;
                    }

                    max = right - left + 1 > max? right - left + 1: max;
            }
            return max;
    }
}