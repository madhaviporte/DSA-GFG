class Solution {
    public ArrayList<Integer> rotation(int n) {
        // code here
        int[] bit = new int[n + 1];
                int[] ans = new int[n];

                for (int i = 1; i <= n; i++) {
                    bit[i] = i & -i;
                }

                int rank = 0;
                int size = n;

                for (int k = 1; k <= n; k++) {
                    rank = (rank + k) % size;

                    int pos = 0;
                    int target = rank + 1;

                    for (int step = Integer.highestOneBit(n);
                         step > 0; step >>= 1) {

                        int next = pos + step;

                        if (next <= n && bit[next] < target) {
                            pos = next;
                            target -= bit[next];
                        }
                    }

                    ans[pos] = k;

                    for (int j = pos + 1; j <= n; j += j & -j) {
                        bit[j]--;
                    }

                    size--;

                    if (size > 0) {
                        rank %= size;
                    }
                }

                ArrayList<Integer> result = new ArrayList<>();

                for (int x : ans) {
                    result.add(x);
                }

                return result;
    }
}