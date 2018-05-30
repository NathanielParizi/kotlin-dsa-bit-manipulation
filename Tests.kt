object Tests {
    @JvmStatic
    fun main(args: Array<String>) {
        check(singleNumber(intArrayOf(-2,4,4)) == -2)
        check(isSet(13,2) && clearBit(13,2) == 9 && countSetBits(13) == 3)
        check(countSetBits(-1) == 32 && isSet(Int.MIN_VALUE,31))
        println("Tests passed")
    }
}
