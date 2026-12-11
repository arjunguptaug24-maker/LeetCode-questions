import java.util.*;
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int i: nums1){
            set.add(i);
        }
        for(int j : nums2){
            if(set.contains(j)){
                list.add(j);
                set.remove(j);
                
            }
        }
        return list.stream().mapToInt(Integer::intValue).toArray();


        

        
    }
}