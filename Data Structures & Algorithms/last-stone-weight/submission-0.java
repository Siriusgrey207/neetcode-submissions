class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>();

        // Convert the stones to negative values.
        for (int stone : stones) {
            maxHeap.offer(-stone);
        }

        // Now the two smallest values represent the heaviest stones.
        while (maxHeap.size() > 1) {
            int first = maxHeap.poll();
            int second = maxHeap.poll();
            if (second > first) {
                maxHeap.offer(first - second);
            }
        }

        maxHeap.offer(0);
        return Math.abs(maxHeap.peek());
    }
}
