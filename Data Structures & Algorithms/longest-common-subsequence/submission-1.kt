class Solution {
    fun longestCommonSubsequence(text1: String, text2: String): Int {
        val cache = mutableMapOf<Pair<Int, Int>, Int>()
        fun traverse(l: Int, r: Int): Int {
            if (l !in text1.indices || r !in text2.indices) return 0

            return cache.getOrPut(l to r) {
                if (text1[l] == text2[r]) {
                    1 + traverse(l + 1, r + 1)
                } else {
                    maxOf(
                        traverse(l + 1, r),
                        traverse(l, r + 1)
                    )
                }
            }
        }
        return traverse(0, 0)
    }
}
