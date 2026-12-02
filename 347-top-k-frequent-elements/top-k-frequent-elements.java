class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int i:nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        
        PriorityQueue<Integer>H=new PriorityQueue<>(
            (a,b) -> hm.get(a) - hm.get(b)
        );

        for(int i:hm.keySet()){
            H.add(i);

            if(H.size()>k){
                H.poll();
            }
        }

        int arr[]=new int[k];
        int m=0;
        for(int i:H){
            arr[m]=i;
            m++;
        }
        return arr;
    }
}