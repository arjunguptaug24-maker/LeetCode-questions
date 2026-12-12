import java.util.*;
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        
        for(int i = 0 ; i<nums.length-2 ; i++){
            if(i>0 &&nums[i] == nums[i-1]){
                continue;
            }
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
                    result.add(list);
                    j++;
                    k--;
                    while(k>j && nums[j] == nums[j-1]){
                    j++;
                    }
                    while(k>j && nums[k] == nums[k+1]){
                        k--;
                    }

                }
            }
        }
        return  result; 
        
        

    }
}