class Solution {
    fun foreignDictionary(words: Array<String>): String {
        val graph = mutableMapOf<Char, MutableSet<Char>>()
        val inDegree = mutableMapOf<Char, Int>()
        for (word in words) {
            for (c in word) {
                inDegree[c] = 0
            }
        }

        fun sorted(left: String, right: String): Boolean {
            for (i in left.indices) {
                val l = left[i]
                if (i !in right.indices) return false
                val r = right[i]
                if (l != r) {
                    if (graph.getOrPut(r){ mutableSetOf() }.add(l)) {
                        inDegree[l] = inDegree[l]!! + 1
                    }                    
                    break
                }
            }

            return true
        }

        for (i in 1..words.lastIndex) {
            if (!sorted(words[i - 1], words[i])) return ""
        }

        val queue = ArrayDeque<Char>()
        for ((k,v) in inDegree) if (v == 0) queue.add(k)
        val order = StringBuilder()
        while (queue.isNotEmpty()) {
            val c = queue.removeFirst()
            order.append(c)
            
            graph[c]?.let {
                for (node in it) {
                    inDegree[node] = inDegree[node]!! - 1
                    if (inDegree[node] == 0) {
                        queue.addLast(node)
                    }
                }
            }
        }

        return if (order.length == inDegree.size) order.reversed().toString() else "" 
    }
}
