class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {

        Map<Integer,Integer>hm=new HashMap<>();
        int count=0;

        for(int i=0;i<nums1.length;i++){
            for(int j=0;j<nums2.length;j++){
                int val=nums1[i]+nums2[j];
                hm.put(val,hm.getOrDefault(val,0)+1);
            }
        }

         for(int i=0;i<nums3.length;i++){
            for(int j=0;j<nums4.length;j++){
                int val=nums3[i]+nums4[j];
                int req=-val;

                if(hm.containsKey(req)){
                    count+=hm.getOrDefault(req,0);
                }
            }
        }
        
        return count;
    }
}