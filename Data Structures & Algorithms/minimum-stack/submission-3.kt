class MinStack() {
    private val stack = ArrayDeque<Pair<Int, Int>>()

    fun push(`val`: Int) {
        if (stack.isEmpty()) {
            stack.add(`val` to `val`)
        } else {
            stack.add(`val` to minOf(`val`, stack.last().second))
        }
    }

    fun pop() {
        if (stack.isNotEmpty()) stack.removeLast()
    }

    fun top(): Int {
        return if (stack.isNotEmpty()) stack.last().first else -1
    }

    fun getMin(): Int {
        return if (stack.isNotEmpty()) stack.last().second else -1
    }
}
