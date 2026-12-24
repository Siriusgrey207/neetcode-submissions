class Solution:
    def getOrder(self, tasks: List[List[int]]) -> List[int]:
        # To every task, appends it's index in the list of tasks.
        for i, t in enumerate(tasks):
            t.append(i)

        # Sort the list of tasks based on the enqueue time.
        tasks.sort(key = lambda t : t[0])

        res = []
        minHeap = []
        i = 0 # The current task we have added to the minHeap
        time = tasks[0][0] 

        while minHeap or i < len(tasks):
            # Add all the tasks that should be added to the minHeap after the last task has finished processing.
            while i < len(tasks) and time >= tasks[i][0]:
                heapq.heappush(minHeap, [tasks[i][1], tasks[i][2]])
                i += 1
            
            # Process the current task
            # If there are no tasks to process in the heap, the CPU is idle.
            if not minHeap:
                time = tasks[i][0]
            
            # If there are tasks in the minHeap, process them
            else:
                processingTime, taskIndex = heapq.heappop(minHeap)
                time += processingTime
                res.append(taskIndex)

        return res