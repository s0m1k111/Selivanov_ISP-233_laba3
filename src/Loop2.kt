fun main() {
    /*var number = 1
    while (number <= 5) {
        println("Число: $number")
        number++
    }*/
    /*var number = 1
    while (number <= 10) {
        println(number)
        number++
        if(number == 5)
        {
            println("Отсанавливаемся на $number")
            break
        }
    }*/
    var number = 0
    while (number < 10) {
        number++
        if (number == 3) {
            println("Пропускаем $number")
            continue
        }
        println(number)
    }
}