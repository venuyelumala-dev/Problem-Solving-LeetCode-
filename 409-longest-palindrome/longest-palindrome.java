class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer>map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        boolean odd=false;
        int count=0;
        int i=0;
        List<Character>l=new ArrayList<>(map.keySet());
       while(i<l.size()){
        char v=l.get(i);
        if(map.get(v)>=2){
            int pairs=(map.get(v)/2)*2;
            count+=pairs;
            map.put(v,map.get(v)-pairs);
        }
         if(map.get(v)==1){
            odd=true;
            map.put(v,map.get(v)-1);
        }
        else{
            count+=0;
        }
        i++;
       }
       if(odd){
        count+=1;
       }
       return count;
    }
}