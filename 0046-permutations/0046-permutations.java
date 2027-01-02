class Solution {
    public List<List<Integer>> permute(int[] nums){

        // Brute Force Using extra Space!

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> list = new ArrayList<>();

        boolean[] map = new boolean[nums.length];

        func(nums, list, map, result);

        return result;

    }

    public void func(int[] nums, List<Integer> list, boolean[] map, List<List<Integer>> result){

        if(list.size() == nums.length){
            result.add(new ArrayList<>(list));
            return;
        }

        for(int i = 0; i < nums.length; i++){

            if(!map[i]){

                map[i] = true;
                list.add(nums[i]);

                func(nums, list, map, result);

                list.remove(list.size() - 1);
                map[i] = false;
            }
        }
    }
}