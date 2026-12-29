class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int a = 0;
        while(x < 100){
            if(a==t) break;
            if(x<70){
                if((a+fastRate)>t) break;
                a += fastRate;
                x +=1;
            }else{
                if((a+slowRate)>t) break;
                a += slowRate;
                x += 1;
            }
        }
        return x;
    }
}