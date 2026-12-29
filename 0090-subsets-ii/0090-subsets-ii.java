class Solution {

    List<Integer> list = new ArrayList<>();
    List<List<Integer>> result = new ArrayList<>();

    public void recursion(int idx, int[] arr){

        result.add(new ArrayList<>(list));

        for(int i = idx; i < arr.length; i++){

        if(i > idx && arr[i] == arr[i-1])
            continue;

            list.add(arr[i]);
            recursion(i+1, arr);

            list.remove(list.size() - 1);
        }
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {

        Arrays.sort(nums);
        recursion(0, nums);
        return result;
    }
}