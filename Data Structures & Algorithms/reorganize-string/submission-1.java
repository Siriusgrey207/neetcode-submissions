class CharFreqTuple {
    public CharFreqTuple(char c, int freq) {
        this.c = c;
        this.freq = freq;
    }

    public char c;
    public int freq;
}

class Solution {
    public String reorganizeString(String s) {
        // 1. Count char frequencies.
        Map<Character, Integer> charCount = new HashMap<>();
        for (char c : s.toCharArray()) {
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        // Initialise the max heap, most common element at the front.
        PriorityQueue<CharFreqTuple> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.freq, a.freq)
        );

        for (Map.Entry<Character, Integer> entry : charCount.entrySet()) {
            maxHeap.offer(new CharFreqTuple(entry.getKey(), entry.getValue()));
        }

        StringBuilder res = new StringBuilder("");
        CharFreqTuple prev = null;

        while (prev != null || !maxHeap.isEmpty()) {
            if (prev != null && maxHeap.isEmpty()) { return ""; }

            // Get the most freq char and add it to the string.
            CharFreqTuple current = maxHeap.poll();
            int cnt = current.freq - 1;
            char c = current.c;
            res.append(c);

            // Readd the previous char to the heap.
            if (prev != null) {
                maxHeap.offer(new CharFreqTuple(prev.c, prev.freq));
                prev = null;
            }

            // If the new count of the current char is > 0, record it as the prev char.
            if (cnt != 0) {
                prev = new CharFreqTuple(c, cnt);
            }
        }

        return res.toString();
    }
}