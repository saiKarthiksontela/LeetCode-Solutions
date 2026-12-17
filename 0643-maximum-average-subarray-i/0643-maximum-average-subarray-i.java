class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int s = 0,sum = 0;
        int n = nums.length;

        for(int i=0;i<k;i++){
                s += nums[i];
        }
        sum = s;
        for(int i=k;i<n;i++){
            s = s+nums[i]-nums[i-k];
            if(s>sum)
                sum = s;
        }
        return (double)sum/k;
    }
}