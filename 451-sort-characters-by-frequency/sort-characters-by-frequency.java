class Solution {
    public String frequencySort(String s) {
        String n="";
        HashMap<Character,Integer>map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        ArrayList<Character>l=new ArrayList<>(map.keySet());
        l.sort((a,b)->map.get(b)-map.get(a));
        for(char key:l){
            int j=map.get(key);
            for(int i=0;i<j;i++){
                n+=key;
            }
        }
return n;

        
    }
}