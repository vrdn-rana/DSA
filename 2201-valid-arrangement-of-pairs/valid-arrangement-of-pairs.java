class Solution {
    public void dfs(HashMap<Integer, Deque<Integer>> adj, List<int[]> ans, int node) {
        Deque<Integer> neighbors = adj.get(node);
        while (neighbors != null && !neighbors.isEmpty()) {
            int value = neighbors.pollFirst();
            dfs(adj, ans, value);
            ans.add(new int[]{node, value});
        }
    }

    public int[][] validArrangement(int[][] pairs) {
        HashMap<Integer, Integer> id = new HashMap<>();
        HashMap<Integer, Integer> od = new HashMap<>();
        HashMap<Integer, Deque<Integer>> adj = new HashMap<>();

        for (int i = 0; i < pairs.length; i++) {
            od.merge(pairs[i][0], 1, Integer::sum);
            id.merge(pairs[i][1], 1, Integer::sum);
            adj.computeIfAbsent(pairs[i][0], k -> new ArrayDeque<>()).addLast(pairs[i][1]);
        }

        int sn = pairs[0][0];
        for (int key : od.keySet()) {
            int eu = od.get(key) - id.getOrDefault(key, 0);
            if (eu == 1) {
                sn = key;
                break;
            }
        }

        List<int[]> ans = new ArrayList<>();
        dfs(adj, ans, sn);
        Collections.reverse(ans);
        return ans.toArray(new int[pairs.length][2]);
    }
}