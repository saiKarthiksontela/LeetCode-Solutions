class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);
        
        HashSet<List<Integer>> result = new HashSet<>();

        int totalsubsets = 1 << nums.length;

        func(0, totalsubsets, nums, result);

        return new ArrayList<>(result);

    }

    public void func(int idx, int totalsubsets, int[] arr, HashSet<List<Integer>> result){


            if(idx == totalsubsets)
                return;

            List<Integer> list = new ArrayList<>();
            for(int i = 0 ; i < arr.length ; i++){
                if((idx & 1 << i) != 0){
                    list.add(arr[i]);
                }
            }

            result.add(new ArrayList(list));

            func(idx + 1, totalsubsets, arr, result);
    }
}