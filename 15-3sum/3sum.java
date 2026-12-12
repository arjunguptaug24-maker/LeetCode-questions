import java.util.*;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        HashSet<List<Integer>> set = new HashSet<>();
        
        for(int i = 0 ; i<nums.length-2 ; i++){
            int j = i+1;
            int k = nums.length-1;
            while(k>j){
                int ans = nums[i] +  nums[j] + nums[k];
                if(ans>0 ){
                    k--;

                }
                else if(ans<0){
                    j++;


                }
                else{
                    List<Integer> list = new ArrayList<>();
                    list.add(nums[i]);
                    list.add(nums[j]);
                    list.add(nums[k]);
                    set.add(list);
                    j++;
                    k--;

                }
            }
        }
        return  new ArrayList<>(set); 
        
        

    }
}