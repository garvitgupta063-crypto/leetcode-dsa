class Solution {
    public int secondHighest(String s) {
        char[] arr = s.toCharArray();
        int max = -1;
        int smax = -1;
        for(int i=0;i<arr.length;i++){
             if(arr[i] >= '0' && arr[i] <= '9'){
                int num = arr[i] - '0';
                if(num>max){
                    smax = max;
                    max = num;
                }else if(num!=max && num>smax){
                    smax = num;
                }
            }
        }
        return smax;
    }
}