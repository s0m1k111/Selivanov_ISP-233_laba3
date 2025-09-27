import kotlin.random.Random
fun main() {
    //Задание 1
    /*val target = Random.nextInt(1, 51)
    println("Угадай число от 1 до 50")

    while (true) {
        print("Введи число: ")
        val input = readln().toInt()

        when {
            input < target -> println("Загаданное число больше.")
            input > target -> println("Загаданное число меньше.")
            else -> {
                println("Поздравляю! Ты угадал число: $target")
                break
            }
        }
    }*/
    //Задание 2
    //countVowels()

    //Задание 3
    /*print("Введите число чтобы вам вывело результат (от 1 до N)")
    val n = readln().toInt()
    val target = 50
    var number = 1
    while (number <= target) {
        println(number)
        number++
    }*/

    //Задание 4
    //generator_passow()

    //Задание 5
    val otzivi = listOf("Ты крутой", "Супер")
    print("Напиши свое имя: ")
    val name = readLine()
    print("")

    print("Вопрос 1: ты лол или кек")
    val pervoe = readLine()
    print("Вопрос 2: CS2 or CSGO")
    val vtoroe = readLine()
    print("Вопрос 3: суши или пицца")
    val tretie = readLine()
}
//Задание 2
/*fun countVowels()
{
    print("Введите строку: ")
    val stroka: String = readln()
    var count = 0
    val glasnie = setOf('а','э','ы','у','о','и','е','ё','ю','я')
    for(i in stroka.lowercase())
    {
        if(i in glasnie)
        {
            count++
        }
    }
    //print("Всего гласных букв в вашем предложении: $count")
    return print("Всего гласных букв в вашем предложении: $count")
}*/
//Задание 4
/*fun generator_passow()
{
    val big_bykvi = "АБВГДЕЁЖЗИКЛМНОПРСТУФЧЦЧШЩЪЬЭЮЯ"
    val malenkie_bykvi = "АБВГДЕЁЖЗИКЛМНОПРСТУФЧЦЧШЩЪЬЭЮЯ".lowercase()
    val cifri = "0123456789"
    val znaki = "!@#$%^&*()"
    val vse = big_bykvi+malenkie_bykvi+cifri+znaki
    var pass = ""
    val randomik = (8..16)
    for(i in randomik)
    {
        val kk = (0 until vse.length).random()
        pass += vse[kk]
    }
    println(pass)
}*/
