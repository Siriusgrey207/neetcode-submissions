class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxStones = new PriorityQueue<>();

        for (int stone : stones) {
            maxStones.offer(-stone);
        }

        while (maxStones.size() > 1) {
            int first = maxStones.poll();
            int second = maxStones.poll();
            
            if (second > first) {
                maxStones.offer(first - second);
            }
        }

        maxStones.offer(0);
        return Math.abs(maxStones.peek());
    }
}
