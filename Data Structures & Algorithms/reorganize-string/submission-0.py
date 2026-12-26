class Solution:
    def reorganizeString(self, s: str) -> str:
        count = Counter(s) # HashMap, char <-> frequency of char
        maxHeap = [[-cnt, char] for char, cnt in count.items()]
        heapq.heapify(maxHeap) # O(n) operation

        prev = None # The previous char added to the result string
        res = ""

        while maxHeap or prev:
            if prev and not maxHeap:
                return ""

            cnt, char = heapq.heappop(maxHeap)
            res += char
            cnt += 1

            # Readd the previouslt removed char from the heap.
            if prev:
                heapq.heappush(maxHeap, prev)
                prev = None
            
            # Record the char that we just added to the result string.
            if cnt != 0:
                prev = [cnt, char]
        
        return res
        
