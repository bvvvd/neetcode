class Solution {
    fun evalRPN(tokens: Array<String>): Int {
        val stack = ArrayDeque<Int>()
        for (token in tokens) {
            when(token) {
                "+" -> stack.addLast(stack.removeLast() + stack.removeLast())
                "-" -> {
                    val right = stack.removeLast()
                    var left = stack.removeLast()
                    stack.addLast(left - right)
                }
                "*" -> stack.addLast(stack.removeLast() * stack.removeLast())
                "/" -> {
                    val right = stack.removeLast()
                    var left = stack.removeLast()
                    stack.addLast(left / right)
                }
                else -> stack.addLast(token.toInt())
            }
        }

        return stack.removeLast()
    }
}
