class Solution {
    public String largestOddNumber(String num) {
        String ans = "";
        int a = -1;
        int i = num.length() - 1;
        while(i>=0){
            int ch = num.charAt(i) - '0';
            if(ch % 2 == 1){
                a = 1;
                break;
            }
            i--;
        }
        if(a == -1){
            return "";
        }
        return num.substring(0,i+1);
    }
}