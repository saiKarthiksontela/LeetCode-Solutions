class Solution {

    List<Integer> list = new ArrayList<>();
    List<List<Integer>> result = new ArrayList<>();


    public void recursion(int idx, int[] nums){

        result.add(new ArrayList<>(list));

        for(int i = idx; i < nums.length; i++){

            list.add(nums[i]);

            recursion(i+1, nums);

            list.remove(list.size() - 1);
        }
    }
    public List<List<Integer>> subsets(int[] nums) {

        recursion(0, nums);
        return result;
    }
}