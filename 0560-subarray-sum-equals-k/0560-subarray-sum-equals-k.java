class Solution {
    public int subarraySum(int[] nums, int k) {
      int prefix_sum=0;
       int count=0;

       HashMap<Integer , Integer> map= new HashMap<>();
       map.put(0,1);

        for(int r=0; r<nums.length; r++){
            prefix_sum+=nums[r];

          int target=prefix_sum-k;

          if(map.containsKey(target)){
            count=count + map.get(target);
          }
        map.put(prefix_sum, map.getOrDefault(prefix_sum,0)+1);
        }
        return count;  
    }
}