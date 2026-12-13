class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(Character.isDigit(c)){
                int d = c - '0';
                sb.append((char)(s.charAt(i-1)+d));
            }else{
                sb.append(c);
            }
        }
        return sb.toString();
    }
}