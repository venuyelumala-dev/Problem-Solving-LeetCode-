class Solution {
    public boolean lemonadeChange(int[] bills) {
        boolean canReturn=false;
        int fiveDollar=0;
        int tenDollar=0;
        int twentyDollar=0;
        int i=0;
        while(i<bills.length){
            if(bills[i]==5 ){
                fiveDollar++;
                canReturn=true;
            }
            else if(bills[i]==10 ){
                if(fiveDollar==0){
                    return false;
                    
                }
                else{
            tenDollar++;
                fiveDollar--;
                 canReturn=true;
                }
            }
            else if(bills[i]==20  ){
                if(fiveDollar>=1 && tenDollar>=1){
                twentyDollar++;
                fiveDollar--;
                tenDollar--;
                 canReturn=true;
                }
                else if(fiveDollar>=3){
                    twentyDollar++;
                    fiveDollar-=3;
                     canReturn=true;
                }
                else{
                     return false;
                }
            }
            i++;
        }
        return canReturn;
    }
}