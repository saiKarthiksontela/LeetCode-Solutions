class Solution {

        List<Integer> temp = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        backtrack(0, candidates, target);
        return result;
    }

    public void backtrack(int idx, int[] arr, int target){

        if(target == 0){
            result.add(new ArrayList<>(temp));
            return;
        }

        for(int i = idx; i < arr.length; i++){

            if(arr[i] <= target){

                temp.add(arr[i]);

                backtrack(i, arr, target - arr[i]);

                temp.remove(temp.size()-1);
            }
            

        }
    }
}