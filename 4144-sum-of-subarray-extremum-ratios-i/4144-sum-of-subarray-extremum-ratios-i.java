class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans=0;
        for(int i=0;i<nums.length;i++){
            int min=Integer.MAX_VALUE;
            int max=-1;
            for(int j=i;j<nums.length;j++){
                if(nums[j]>max){
                    max=nums[j];
                }
                if(nums[j]<min){
                    min=nums[j];
                }
                ans+=(double)max/min;
            }
        }
        return ans;
    }
}