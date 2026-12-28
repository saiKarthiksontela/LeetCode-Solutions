class Solution {

    List<Integer> temp = new ArrayList<>();
    List<List<Integer>> result = new ArrayList();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);
        backtrack(0, candidates, target);
        return result;
    }

    public void backtrack(int idx, int[] arr, int target){

        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }


        for(int i = idx; i < arr.length; i++){

            if(i > idx && arr[i] == arr[i-1])
                continue;

            if(arr[i] <= target){
                temp.add(arr[i]);

            backtrack(i + 1, arr, target - arr[i]);

            temp.remove(temp.size() - 1);
            }
        } 
    }
}