class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer>hm=new HashSet<>();
        int max=0;
        int ele=0;
        for(int i:nums){
            hm.add(i);
        }
        for(int num:hm){
            int count=0;
            int current=0;
            if(!hm.contains(num-1)){
                count=1;
                current=num;

                while(hm.contains(current+1)){
                count++;
                current++;
            }
            }
            max=Math.max(count,max);
        }
        return max;
    }
}