class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        HashSet<List<Integer>> result = new HashSet<>();
        

        for(int i = 0; i < nums.length; i++){

            HashSet<Integer> set = new HashSet<>();

            for(int j = i+1; j < nums.length; j++){

                int k = -(nums[i] + nums[j]);

                if(set.contains(k)){

                    List<Integer> list = new ArrayList<>(Arrays.asList(nums[i], nums[j], k));
                    list.sort(null);
                    result.add(list);
                    
                }
                set.add(nums[j]);
            }
        }
        return new ArrayList<>(result);
        
    }
}