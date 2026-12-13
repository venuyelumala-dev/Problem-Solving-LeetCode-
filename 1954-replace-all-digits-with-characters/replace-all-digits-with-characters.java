class Solution {
    public  char shift(char ch,int x){
        char z=(char)(ch+x);
        return z;
    }
    public String replaceDigits(String s) {
        String a="";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='a' && ch<='z'){
                a+=ch;
            }
            else{
                char r=shift(s.charAt(i-1),ch-'0');
                a+=r;
            }
        }
        return a;
    }
}