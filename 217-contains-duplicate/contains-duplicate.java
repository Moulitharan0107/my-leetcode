class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer>hm=new HashSet<>();
        for(int i:nums){
            if(!hm.contains(i)){
                hm.add(i);
            }
            else{
                return true;
            }
        }
        return false;
    }
}