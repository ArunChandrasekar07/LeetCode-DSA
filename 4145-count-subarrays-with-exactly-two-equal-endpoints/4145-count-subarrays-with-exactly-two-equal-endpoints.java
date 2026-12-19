class Solution {
    public int countSubarrays(int[] nums) {
        HashSet<Integer> hs=new HashSet<>();
        int ans=0;
        for(int i=0;i<nums.length;i++){
            if(hs.contains(nums[i])){
                ans++;
            }
            hs.add(nums[i]);
        }
        return ans;
    }
}