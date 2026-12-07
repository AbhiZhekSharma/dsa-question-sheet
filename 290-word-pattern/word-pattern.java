class Solution {
    public boolean wordPattern(String pattern,String s) {
        String[] words=s.split(" ");
        if(pattern.length()!=words.length)return false;
        return solve(pattern,words,0,new HashMap<>());
    }
    boolean solve(String p,String[] w,int i,HashMap<Character,String> map){
        if(i==p.length())return true;

        char ch=p.charAt(i);
        if(map.containsKey(ch)){
            if(!map.get(ch).equals(w[i]))return false;
        }
        else{
            if(map.containsValue(w[i]))return false;
            map.put(ch,w[i]);
        }
        return solve(p,w,i+1,map);
    }
}