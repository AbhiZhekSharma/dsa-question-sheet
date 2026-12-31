class Solution {
    public String destCity(List<List<String>> paths) {
        HashSet<String> set = new HashSet<>();
        for(List<String> path:paths){
            set.add(path.get(0));              //0 is for st cities
        }
        for(List<String> path:paths){
           if(!set.contains(path.get(1))) {    //1 is for ending city
            return path.get(1);
           }
        }
        return "";
    }
}
//Remove all the starting cities jo bchega is the destination city
// A B C D   = A