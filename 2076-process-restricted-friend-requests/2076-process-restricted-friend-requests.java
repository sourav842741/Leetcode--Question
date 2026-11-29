
class Solution {

    int[] parent;
    int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already connected
            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int x = find(r[0]);
                int y = find(r[1]);

                if ((pu == x && pv == y) ||
                    (pu == y && pv == x)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(pu, pv);
                ans[i] = true;
            }
        }

        return ans;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int x, int y) {
        x = find(x);
        y = find(y);

        if (x == y) return;

        if (rank[x] < rank[y]) {
            parent[x] = y;
        } 
        else if (rank[x] > rank[y]) {
            parent[y] = x;
        } 
        else {
            parent[y] = x;
            rank[x]++;
        }
    }
}