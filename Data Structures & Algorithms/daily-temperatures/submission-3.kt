class Solution {
    fun dailyTemperatures(temperatures: IntArray): IntArray {
        val stack = ArrayDeque<Int>()
        val future = IntArray(temperatures.size)
        for (i in future.lastIndex downTo 0) {
            while (stack.isNotEmpty() && temperatures[stack.getLast()] <= temperatures[i]) stack.removeLast()
            if (stack.isNotEmpty()) future[i] = stack.getLast() - i
            stack.addLast(i)
        }

        return future
    }
}
