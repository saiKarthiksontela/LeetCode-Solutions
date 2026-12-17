class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int c = 0,sum = 0;

        for(int i=0;i<k;i++){
                sum += arr[i];
        }
        if((sum/k) >= threshold){
            c++;
        }
        for(int i=k;i<arr.length;i++){
                
                sum = sum+arr[i]-arr[i-k];
                if((sum/k)>=threshold){
                    c++;
                }
        }
        return c;
    }
}