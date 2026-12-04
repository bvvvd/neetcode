class Solution {
    fun diffWaysToCompute(expression: String): List<Int> {
        val cache = mutableMapOf<Pair<Int, Int>, List<Int>>()
        fun compute(left: Int, right: Int): List<Int> {
            return cache.getOrPut(left to right) {
                val values = mutableListOf<Int>()
                for (i in left..right) {
                    val c = expression[i]

                    if (!c.isDigit()) {
                        val leftValues = compute(left, i - 1)
                        val rightValues = compute(i + 1, right)

                        for (l in leftValues) {
                            for (r in rightValues) {
                                when (c) {
                                    '+' -> values.add(l + r)
                                    '-' -> values.add(l - r)
                                    else -> values.add(l * r)
                                }
                            }
                        }
                    }
                }

                if (values.isEmpty()) values.add(expression.substring(left..right).toInt())
                values
            }
        }

        return compute(0, expression.lastIndex)
    }
}
