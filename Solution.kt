fun singleNumber(values: IntArray) = values.fold(0) { acc, v -> acc xor v }
private fun mask(bit: Int): Int {
    require(bit in 0..31)
    return 1 shl bit
}
fun isSet(value: Int, bit: Int) = (value and mask(bit)) != 0
fun clearBit(value: Int, bit: Int) = value and mask(bit).inv()
fun countSetBits(value: Int): Int {
    var x = value
    var count = 0
    while (x != 0) { x = x and (x-1); count++ }
    return count
}

fun main() {
    println(singleNumber(intArrayOf(4,1,2,1,2)))
}
