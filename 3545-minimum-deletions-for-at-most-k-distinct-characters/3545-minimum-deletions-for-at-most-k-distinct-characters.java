class Solution {
    public int minDeletion(String s, int k) {
        int[] feq = new int[26];
        for(char ch : s.toCharArray()){
            feq[ch-'a']++;
        }
        Arrays.sort(feq);
        int delitions = 0;
        for(int i=0; i<26-k; i++){
            delitions += feq[i];
        }
        return delitions;
        
    }
}