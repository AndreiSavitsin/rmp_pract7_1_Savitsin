import java.lang.NumberFormatException
fun main()
{
    try{
        println("Введите первый член прогрессии:")
        var a1 = readln()!!.toDouble()
        println("Введите пятый член прогрессии:")
        var a5 = readln()!!.toDouble()
        println("Введите номер члена N:")
        var n = readln()!!.toInt()
        while (n<=0)
        {
            println("Ошибка: N должно быть больше 0")
            println("Введите номер члена N:")
            n = readln()!!.toInt()
        }
        var d = (a5-a1)/4
        var an = a1+(n-1)*d
        var sumN = (a1+an)*n/2
        println("$n-й член прогрессии: $an")
        println("Сумма $n членов: $sumN")
    }catch (e: NumberFormatException)
    {
        println("Нужно ввести число")
    }}
