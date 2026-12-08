class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum=0;
        double max=0;
        double win_sum=0;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        win_sum=sum;
        max=sum/k;
        for(int i=k;i<nums.length;i++){
            win_sum+=nums[i]-nums[i-k];
            double avg=win_sum/k;
            max=Math.max(avg,max);
        }
        return max;
    }
}