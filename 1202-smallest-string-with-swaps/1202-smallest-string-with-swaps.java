class Solution {

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        char[] ar = s.toCharArray();

        int[][] arr = pairs.stream()
                .map(list -> list.stream().mapToInt(Integer::intValue).toArray())
                .toArray(int[][]::new);

        int n = s.length();
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect pairs
        for (int i = 0; i < arr.length; i++) {
            int a = find(parent, arr[i][0]);
            int b = find(parent, arr[i][1]);

            parent[a] = b;
        }

        TreeMap<Integer, PriorityQueue<Character>> map = new TreeMap<>();

        // Store characters
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).add(ar[i]);
        }

        // Replace characters
        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            ar[i] = map.get(root).poll();
        }

        return new String(ar);
    }

    public int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}