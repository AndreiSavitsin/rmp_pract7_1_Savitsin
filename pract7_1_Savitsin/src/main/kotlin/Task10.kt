import java.lang.NumberFormatException
fun main()
{
    try{
        println("Введите R:")
        var R = readln()!!.toDouble()
        println("Введите r:")
        var r = readln()!!.toDouble()
        println("Введите h:")
        var h = readln()!!.toDouble()
        while (R<=0 || r<=0 || h<=0)
        {
            println("Ошибка: все значения должны быть больше 0")
            println("Введите R:")
            var R = readln()!!.toDouble()
            println("Введите r:")
            var r = readln()!!.toDouble()
            println("Введите h:")
            var h = readln()!!.toDouble()
        }
        var l = Math.sqrt(h*h+(R-r)*(R-r))
        var S = Math.PI * (R + r) * l + Math.PI * R * R + Math.PI*r*r
        var V = 1.0/3.0 * Math.PI * h * (R*R+r*r+R*r)
        println("Площадь: $S")
        println("Объём: $V")
    }catch (e: NumberFormatException)
    {
        println("Нужно ввести число")
    }}
