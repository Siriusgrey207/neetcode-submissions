class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparing(a -> a[0]));
        for (int[] point : points) {
            int dist = point[0] * point[0] + point[1] * point[1];
            minHeap.offer(new int[] { dist, point[0], point[1] });
        }

        int[][] res = new int[k][3];
        for (int i = 0; i < k; i++) {
            int[] pointTriplet = minHeap.poll();
            res[i] = new int[] { pointTriplet[1], pointTriplet[2] };
        }

        return res;
    }

    private int distanceSquared(int x, int y) {
        return x * x + y * y;
    }
}
