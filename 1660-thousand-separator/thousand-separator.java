class Solution {
    public String thousandSeparator(int n) {
        String s=String.valueOf(n);
        int len=s.length();
        StringBuilder sb=new StringBuilder();
        int k=0;
        for(int i=len-1;i>=0;i--){

                sb.append(s.charAt(i));
                k++;
            
            if(k%3==0 && i>0){
                 sb.append(".");
            }
           
        }
        return sb.reverse().toString();
    }
}