class Solution {
    fun carFleet(target: Int, position: IntArray, speed: IntArray): Int {
        val cars = position.zip(speed).sortedBy { it.first }
        var fleets = 0
        var eta = 0.0
        for (i in cars.lastIndex downTo 0) {
            val (p,s) = cars[i]

            val distance = target - p
            val time = distance / s.toDouble()
            if (time > eta) {
                fleets++
                eta = time
            }
        }

        return fleets
    }
}
