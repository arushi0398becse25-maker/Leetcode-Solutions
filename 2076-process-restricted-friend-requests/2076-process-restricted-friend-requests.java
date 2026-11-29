class Solution {

    int[] parent;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            boolean valid = true;

            if (pu != pv) {

                for (int j = 0; j < restrictions.length; j++) {

                    int x = find(restrictions[j][0]);
                    int y = find(restrictions[j][1]);

                    if ((pu == x && pv == y) || (pu == y && pv == x)) {
                        valid = false;
                        break;
                    }
                }
            }

            ans[i] = valid;

            if (valid) {
                parent[pu] = pv;
            }
        }

        return ans;
    }
}