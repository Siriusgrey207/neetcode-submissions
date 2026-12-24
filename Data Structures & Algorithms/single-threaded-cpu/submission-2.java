class Solution {
    public int[] getOrder(int[][] tasks) {
        // Index the tasks
        // [[enqueueTime, processingTime, taskIndex in the original array]]
        int[][] indexedTasks = new int[tasks.length][3];

        for (int i = 0; i < tasks.length; i++) {
            int[] currentTask = tasks[i];
            indexedTasks[i] = new int[] { currentTask[0], currentTask[1], i };
        }

        // Sort the tasks based on enqueueTime (first element in each array)
        Comparator<int[]> comparator = (int[] a, int[] b) -> Integer.compare(a[0], b[0]);
        Arrays.sort(indexedTasks, comparator);

        // Define some vars
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]));
        List<Integer> order = new ArrayList<>();
        int time = indexedTasks[0][0];
        int index = 0;

        // Keep the algirhtm running until there are no more tasks to process or in the heap.
        while (index < indexedTasks.length || minHeap.size() > 0) {
            // Add any tasks that should be added to the heap
            while (index < indexedTasks.length && time >= indexedTasks[index][0]) {
                minHeap.offer(new int[] { indexedTasks[index][1], indexedTasks[index][2] });
                index++;
            }

            // Process a task from the minHeap
            if (minHeap.isEmpty()) {
                time = indexedTasks[index][0];
            } else {
                int[] taskToProcess = minHeap.poll();
                time += taskToProcess[0];
                order.add(taskToProcess[1]);
            }
        }

        return order.stream().mapToInt(Integer::intValue).toArray();
    }
}