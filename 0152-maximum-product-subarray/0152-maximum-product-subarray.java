class Solution {
    public int maxProduct(int[] nums) {
       int min_e=nums[0];
      int max_e=nums[0];
      int res=nums[0];
      int n=nums.length;

    for(int i=1; i<n; i++){
       int v1=nums[i];
       int v2=min_e * nums[i];
       int v3=max_e*nums[i];

       max_e=Math.max(v1,Math.max(v2,v3));
       min_e=Math.min(v1,Math.min(v2,v3));

       res=Math.max(res, Math.max(max_e, min_e));
}
return res;
    }
}