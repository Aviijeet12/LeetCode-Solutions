class Solution {
    public int minimumBuckets(String s) {
        int cnt = 0;
        int i=0;
        while(i<s.length()){
            char c = s.charAt(i);
            if(c=='H'){
                if(i<s.length()-1&&s.charAt(i+1)=='.'){
                    cnt++;
                    i+=3;
                }else if(i>0&&s.charAt(i-1)=='.'){
                    cnt++;
                    i++;
                }else{
                    return -1;
                }
            }else{
                i++;
            }
        }
        return cnt;
    }
}