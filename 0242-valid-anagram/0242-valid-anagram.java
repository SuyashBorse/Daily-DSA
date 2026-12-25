class Solution {
    public boolean isAnagram(String s, String t) {

        int ss = s.length();
        int tt = t.length();

        if(ss != tt){
            return false;
        }else{
            int count[] = new int[26];
         

        for(int i=0; i < ss; i++){
            count[s.charAt(i)-'a']++;
        }

        for(int i=0; i < tt; i++){
            count[t.charAt(i)-'a']--;
        }

        for(int i=0; i < count.length; i++){
            if(count[i] != 0){
                return false;
            }
        } return true;
        }
    }
}