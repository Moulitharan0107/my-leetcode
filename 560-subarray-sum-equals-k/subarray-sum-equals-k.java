class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        int count=0;
        int prefix_sum=0;
        hm.put(0,1);
        for(int i=0;i<nums.length;i++){
            prefix_sum+=nums[i];
            int req=prefix_sum-k;
            count+=hm.getOrDefault(req,0);
            hm.put(prefix_sum,hm.getOrDefault(prefix_sum,0)+1);
        }
        return count;
    }
}