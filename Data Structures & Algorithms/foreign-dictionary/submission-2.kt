class Solution {
    fun foreignDictionary(words: Array<String>): String {
        if (words.isEmpty()) return ""
        if (words.size == 1) return words[0]
        val graph = mutableMapOf<Char, MutableSet<Char>>()
        val inDegree = mutableMapOf<Char, Int>()

        fun sorted(left: String, right: String): Boolean {
            var prefix = true
            for (i in left.indices) {
                val l = left[i]
                inDegree.getOrPut(l) { 0 }
                if (i !in right.indices) if (prefix) return false else continue
                val r = right[i]
                inDegree.getOrPut(r) { 0 }
                if (l != r && prefix) {
                    prefix = false
                    if (graph.getOrPut(r){ mutableSetOf() }.add(l)) {
                        inDegree[l] = inDegree[l]!! + 1
                    }
                }
            }

            return true
        }

        println(inDegree)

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
                for (node in HashSet(it)) {
                    inDegree[node] = inDegree[node]!! - 1
                    if (inDegree[node] == 0) {
                        queue.addLast(node)
                    }
                    it.remove(node)
                }
            }
        }

        for ((k,v) in graph) if (v.isNotEmpty()) return ""

        return order.reverse().toString() 
    }
}
