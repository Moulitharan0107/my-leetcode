class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        Map <Integer,Integer> hm=new HashMap<>();
        hm.put(0,1);
        int count=0;
        int p_sum=0;
        for(int i=0;i<nums.length;i++){
            p_sum+=nums[i];
            int req=p_sum-goal;
            count+=hm.getOrDefault(req,0);
            hm.put(p_sum,hm.getOrDefault(p_sum,0)+1);
        }
        return count;
    }
}