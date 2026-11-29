class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = find(parent, requests[i][0]);
            int v = find(parent, requests[i][1]);

            boolean valid = true;

            for (int[] r : restrictions) {
                int a = find(parent, r[0]);
                int b = find(parent, r[1]);

                if ((u == a && v == b) || (u == b && v == a)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                parent[u] = v;
                ans[i] = true;
            }
        }

        return ans;
    }

    public int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }
}