class Solution {
    fun setZeroes(matrix: Array<IntArray>) {
        val m = matrix.size - 1
        val n = matrix[0].size - 1
        var row = false
        var column = false
        for (i in 0..m) {
            for (j in 0..n) {
                if (matrix[i][j] == 0) {
                    if (i == 0) row = true else matrix[0][j] = 0
                    if (j == 0) column = true else matrix[i][0] = 0
                }
            }
        }

        for (i in m downTo 1) {
            for (j in n downTo 1) {
                if (matrix[i][0] == 0 || matrix[0][j] == 0) {
                    matrix[i][j] = 0
                }
            }
        }
        if (row) {
            for (j in 0..n) matrix[0][j] = 0
        }
        if (column) {
            for (i in 0..m) matrix[i][0] = 0
        }
    }
}
