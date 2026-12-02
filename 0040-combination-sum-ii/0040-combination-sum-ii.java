
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        
        List<List<Integer>> ans = new ArrayList<>();
        
        Arrays.sort(candidates);
        
        solve(0, candidates, target, new ArrayList<>(), ans);
        
        return ans;
    }

    void solve(int index, int[] arr, int target,
               List<Integer> ds, List<List<Integer>> ans) {
        
        if (target == 0) {
            ans.add(new ArrayList<>(ds));
            return;
        }

        for (int i = index; i < arr.length; i++) {
            
            // Skip duplicates
            if (i > index && arr[i] == arr[i - 1]) {
                continue;
            }

            // No need to explore further
            if (arr[i] > target) {
                break;
            }

            ds.add(arr[i]);

            // Each element can be used only once
            solve(i + 1, arr, target - arr[i], ds, ans);

            ds.remove(ds.size() - 1);
        }
    }
}
