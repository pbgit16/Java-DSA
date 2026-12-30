class Solution {
    public int maximumSum(int[] arr) {
         int no_delete=arr[0];
        int one_del=Integer.MIN_VALUE;
        int res=arr[0];
        int n=arr.length;

        for(int i=1; i<n; i++){
       int prevnodelete=no_delete;
       int prevoned=one_del;

       no_delete=Math.max(no_delete+arr[i],arr[i]);

       int v2;
       if(prevoned==Integer.MIN_VALUE){
        v2=arr[i];
       }
       else{
        v2=prevoned+arr[i];
       }
       one_del=Math.max(v2, prevnodelete);

       res=Math.max(res, Math.max(one_del,no_delete));
        }
        return res;
    }
}