import java.util.*;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        HashSet<List<Integer>> set = new HashSet<>();
        
        
        for(int i=0 ; i< nums.length ; i++){
        HashMap<Integer , Integer> map = new HashMap<>();
            for(int j = i+1 ; j<nums.length ; j++){
                int required = -nums[i] -nums[j];
                if(map.containsKey(required)){
                List<Integer> list2 = new ArrayList<>();
                    list2.add(nums[i]);
                    list2.add(nums[j]);
                    list2.add(required);
                    Collections.sort(list2);
                    set.add(list2);
            
                }
                map.put(nums[j] ,j);
            }

        }
        return new ArrayList<>(set);
    }
}