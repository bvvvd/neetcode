class Solution {
    fun spiralOrder(matrix: Array<IntArray>): List<Int> {
        val m = matrix.size
        val n = matrix[0].size
        val spiral = mutableListOf<Int>()
        var top = 0
        var bottom = m - 1
        var left = 0
        var right = n - 1

        while (spiral.size < m * n) {
            for (y in left..right) spiral.add(matrix[top][y])
            top++
            for (x in top..bottom) spiral.add(matrix[x][right])
            right--
            if (top <= bottom) for (y in right downTo left) spiral.add(matrix[bottom][y])
            bottom--
            if (left <= right) for (x in bottom downTo top) spiral.add(matrix[x][left])
            left++
        }

        return spiral
    }
}