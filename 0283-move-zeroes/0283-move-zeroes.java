class Solution {
    public void moveZeroes(int[] nums) {
        int l = 0, h = nums.length - 1;
        while(l<h){
            if(nums[h]==0){
                h--;
            }
            else{
                int s = 0;
                if(nums[l]==0){
                    s = l;
                    while(s<h){
                        nums[s] = nums[s+1];
                        s++;
                    }
                    nums[h] = 0;
                    h--;
                }
                if(nums[l]!=0){
                    l++;
                }
            }
            
        }
    }
}