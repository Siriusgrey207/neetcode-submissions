class Solution:
    def minExtraChar(self, s: str, dictionary: List[str]) -> int:
        words = set(dictionary)
        dp = { len(s): 0 }

        def dfs(i):

            if i in dp:
                return dp[i]
            
            # Case: current char is skipped
            res = 1 + dfs(i + 1)

            for j in range(i, len(s)):
                substring = s[i:j+1]
                if substring in words:
                   res = min(res, dfs(j + 1))
            dp[i] = res
            return res

        return dfs(0)

