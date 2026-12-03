class Solution {
    fun isValidSudoku(board: Array<CharArray>): Boolean {
        val rows = mutableMapOf<Int, MutableSet<Char>>()
        val columns = mutableMapOf<Int, MutableSet<Char>>()
        val boxes = mutableMapOf<String, MutableSet<Char>>()

        for (i in board.indices) {
            for (j in board[i].indices) {
                val cell = board[i][j]
                if (cell == '.') continue
                if (!rows.getOrPut(i){ mutableSetOf() }.add(cell)) return false
                if (!columns.getOrPut(j){ mutableSetOf() }.add(cell)) return false
                if (!boxes.getOrPut("${i / 3}:${j / 3}"){ mutableSetOf() }.add(cell)) return false
            }
        }

        return true
    }
}
