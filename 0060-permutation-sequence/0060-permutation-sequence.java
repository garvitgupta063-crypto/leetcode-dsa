class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> list = new LinkedList<Integer>();
        for(int i=1;i<=n;i++) list.add(i);
        int[] arr = new int[n];
        arr[0] = 1;
        for(int i=1;i<n;i++) arr[i] = i*arr[i-1];
        k = k-1;
        StringBuilder sb = new StringBuilder();
        for(int i=n;i>0;i--){
            int ind = k/arr[i-1];
            k = k%arr[i-1];
            sb.append(list.get(ind));
            list.remove(ind);
        }
        return sb.toString();
        
    }
}