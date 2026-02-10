import java.lang.NumberFormatException
fun main()
{
    try{
        println("Введите x:")
        var x = readln()!!.toDouble()
        println("Введите y:")
        var y = readln()!!.toDouble()
        println("Введите z:")
        var z = readln()!!.toDouble()
        var numeratorA = Math.sqrt(Math.abs(x-1))-Math.cbrt(Math.abs(y))
        var denominatorA = 1 + (x*x)/2 + (y*y)/4
        var a = numeratorA / denominatorA
        var b = x * (Math.atan(z)+Math.exp(-(x+3)))
        println("a = $a")
        println("b = $b")
    }catch (e: NumberFormatException)
    {
        println("Нужно ввести число")
    }}