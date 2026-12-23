class Solution {
    public int countPrimes(int n) {
        boolean[] arr=new boolean[n];
        Arrays.fill(arr,true);
        if(n>0){
            arr[0]=false;
        }
        if(n>1){
            arr[1]=false;
        }

        for(int i=0;i*i<n;i++){
            if(arr[i]){
            for(int j=i*i;j<n;j+=i){
                arr[j]=false;
            }
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            if(arr[i]==true){
                count++;
            }
        }
        return count;
    }
}