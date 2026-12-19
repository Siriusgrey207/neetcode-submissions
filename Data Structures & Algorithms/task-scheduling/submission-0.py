class Solution:
    def leastInterval(self, tasks: List[str], n: int) -> int:
        
        # Make a counts map for each task
        counts = Counter(tasks)

        q = deque()
        maxHeap = [-cnt for cnt in counts.values()]
        heapq.heapify(maxHeap)
        time = 0

        while maxHeap or q:
            time += 1
            
            if not maxHeap:
                time = q[0][1]

            else:
                newTaskCount = 1 + heapq.heappop(maxHeap)
                if newTaskCount:
                    pair = [newTaskCount, time + n]
                    q.append(pair)

            if q and q[0][1] == time:
                heapq.heappush(maxHeap, q.popleft()[0])

        return time
        