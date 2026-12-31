class Solution {                 //Checking jo baar baar repeat horha h woh star graph ka center h
    public int findCenter(int[][] edges) {
        int a = edges[0][0];     //2D array
        int b = edges[0][1];
        int c = edges[1][0];
        int d = edges[1][1];
        if(a==c || a==d){         //3 balls-2 Sticks check for comparison
            return a;
        }
        else {
            return b;
        }
    }
}