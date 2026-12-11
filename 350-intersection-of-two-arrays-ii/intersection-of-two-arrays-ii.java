import java.util.*;
class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer , Integer> map1 = new HashMap<>();
        HashMap<Integer, Integer> map2 = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0 ; i<nums1.length ; i++){
            map1.put(nums1[i] , map1.getOrDefault(nums1[i] , 0) + 1);

        }
        for(int j = 0 ; j<nums2.length ; j++){
            map2.put(nums2[j] , map2.getOrDefault(nums2[j], 0 ) + 1);
        }
        for(int keys: map1.keySet()){
            if(map2.containsKey(keys)){
                int min = Math.min(map1.get(keys) , map2.get(keys));
                for(int i = 0 ; i<min ; i++){
                    list.add(keys);
                }

            }
            
        }
        return list.stream().mapToInt(Integer::intValue).toArray();

        
    }
}