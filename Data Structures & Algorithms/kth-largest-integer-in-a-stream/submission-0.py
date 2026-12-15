class KthLargest:

    def __init__(self, k: int, nums: List[int]):
        # Create a min heap with K largest integers
        self.minHeap = nums
        self.k = k

        # Turn the array into a heap in-place and leave k values in the heap
        heapq.heapify(self.minHeap)
        while len(self.minHeap) > k:
            heapq.heappop(self.minHeap)


    def add(self, val: int) -> int:
        # Add the new value
        heapq.heappush(self.minHeap, val)

        # And then remove the smallest one if there is more than k elements
        if len(self.minHeap) > self.k:
            heapq.heappop(self.minHeap)
        return self.minHeap[0]
