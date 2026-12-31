class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        int totalsubsets = 1<<nums.length;
        func(0, totalsubsets, nums, result);
        return result;

    }

    public void func(int idx, int totalsubsets, int[] arr, List<List<Integer>> result){

        if(idx == totalsubsets)
            return;

        List<Integer> list = new ArrayList<>();
        for(int i = 0; i< arr.length; i++){
            if((idx & 1 << i) != 0)
                list.add(arr[i]);
        }
        result.add(new ArrayList(list));

    func(idx + 1, totalsubsets, arr, result);
    }
}