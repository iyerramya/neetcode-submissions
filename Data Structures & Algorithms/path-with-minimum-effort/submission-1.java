class Solution {
    public int minimumEffortPath(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        int[][] distance = new int[m][n];
        for (int[] row : distance) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        distance[0][0] = 0;

        // Each entry contains {row, column, effort}.
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );
        pq.offer(new int[]{0, 0, 0});

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int x = curr[0];
            int y = curr[1];
            int currDistance = curr[2];

            // Ignore an entry if a better path was found afterward.
            if (currDistance > distance[x][y]) {
                continue;
            }

            if (x == m - 1 && y == n - 1) {
                return currDistance;
            }

            for (int[] dir : dirs) {
                int newX = x + dir[0];
                int newY = y + dir[1];

                if (newX < 0 || newX >= m || newY < 0 || newY >= n) {
                    continue;
                }

                int heightDifference = Math.abs(
                    heights[newX][newY] - heights[x][y]
                );
                int newDistance = Math.max(currDistance, heightDifference);

                if (newDistance < distance[newX][newY]) {
                    distance[newX][newY] = newDistance;
                    pq.offer(new int[]{newX, newY, newDistance});
                }
            }
        }

        return 0; // The destination is always reachable.
    }
}