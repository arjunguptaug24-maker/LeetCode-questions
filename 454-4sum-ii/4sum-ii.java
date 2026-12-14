import java.util.*;
class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
       
        int n = nums1.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0 ; i<n ; i++){
            for(int j = 0 ; j< n  ; j++){
                
                int target = nums1[i] + nums2[j] ;
                map.put(target , map.getOrDefault( target , 0 ) +1 );

                 

                }
            
        }
        int count = 0 ;
        for(int k = 0 ; k< n ; k++){



        for(int l = 0 ; l< n ; l++ ){
            if(map.containsKey(-nums4[l] -nums3[k])){
                count = count+ map.get(-nums4[l]-nums3[k]);
            }
        }
        }
        return count;
        
        
    }
}