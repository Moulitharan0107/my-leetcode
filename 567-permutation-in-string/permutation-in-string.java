class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        int s1_len=s1.length();
        int s2_len=s2.length();

        int arr_1[]=new int[26];
        int arr_2[]=new int[26];

        if(s1_len>s2_len){
            return false;
        }

        for(int i=0;i<s1_len;i++){
            arr_1[s1.charAt(i)-'a']++;
            arr_2[s2.charAt(i)-'a']++;
        }

        if(Arrays.equals(arr_1,arr_2)){
            return true;
        }

        for(int i=s1.length();i<s2.length();i++){
            arr_2[s2.charAt(i-s1_len)-'a']--;
            arr_2[s2.charAt(i)-'a']++;

            if(Arrays.equals(arr_1,arr_2)){
                return true;
            }
        }
        
        return false;
    }
}