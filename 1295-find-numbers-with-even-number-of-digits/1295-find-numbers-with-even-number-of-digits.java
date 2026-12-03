class Solution {
    public int findNumbers(int[] nums) {
        int t;
        int n=0;
         for(int i=0;i<nums.length;i++){
             t=0;
               while(nums[i]!=0){
                 nums[i]=nums[i]/10;
                    t++;
               }
               if(t%2==0){
                    n++;
               }
         }
         return n;      
    }
}