
import java.util.ArrayList;
import java.util.List;

public class Solution {

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        /**
         * Solved using backtracking
         */
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> combination = new ArrayList<>();
        backtrack(target, result, combination, 0, candidates);
        return result;
    }

    private void backtrack(int target, List<List<Integer>> result, List<Integer> combination, int start,
            int[] candidates) {
        if (target == 0) {
            result.add(new ArrayList<>(combination));
        }else 
        if (target < 0) {
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            combination.add(candidates[i]);
            backtrack(target - candidates[i], result, combination, i, candidates);
            combination.remove(combination.size() - 1);
        }
    }
    


}
