class Twitter:

    def __init__(self):
        self.count = 0 # Added to the tweet map, for the purposes of keeping track
        # which the most recently added tweets are.
        self.tweetMap = defaultdict(list) # userId -> list of [count, tweetIds]
        self.followMap = defaultdict(set) # userId -> set of followeeIds


    def postTweet(self, userId: int, tweetId: int) -> None:
        self.tweetMap[userId].append([self.count, tweetId])
        self.count -= 1
        

    def getNewsFeed(self, userId: int) -> List[int]:
        res = [] # ordered starting from the most-recently added tweets
        minHeap = []
        self.followMap[userId].add(userId)
        
        for followeeId in self.followMap[userId]:

            # Ensure the followee has at least 1 tweet.
            if followeeId in self.tweetMap:

                # Get the last tweet made by this particular followee
                index = len(self.tweetMap[followeeId]) - 1
                count, tweetId = self.tweetMap[followeeId][index]

                # Add this tweet to the minHeap, the mean heap will sort them based on the count. Smaller count -> more recent post.
                minHeap.append([count, tweetId, followeeId, index - 1])

        heapq.heapify(minHeap)

        while minHeap and len(res) < 10:
            count, tweetId, followeeId, index = heapq.heappop(minHeap)
            res.append(tweetId)

            # Get the next count and tweet made by this specific user
            if index >= 0:
                count, tweetId = self.tweetMap[followeeId][index]
                heapq.heappush(minHeap, [count, tweetId, followeeId, index - 1])
        
        return res


    def follow(self, followerId: int, followeeId: int) -> None:
        self.followMap[followerId].add(followeeId)
        

    def unfollow(self, followerId: int, followeeId: int) -> None:
        if followeeId in self.followMap[followerId]:
            self.followMap[followerId].remove(followeeId)
        
