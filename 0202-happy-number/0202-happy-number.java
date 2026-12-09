class Solution {
    public boolean isHappy(int n) {
        int slow =n;
        int fast=n;
        while(fast!=1){
         slow = fun(slow);
            fast = fun(fun(fast));
         if(slow==fast && slow!=1){
            return false;
         }
        }
        return true;
    }
    int fun(int num){
        int sum=0;
        while(num>0){
        
       int d= num % 10;
        num=num/10;
        sum =sum+ d*d;
    }
    return sum;
    }

}