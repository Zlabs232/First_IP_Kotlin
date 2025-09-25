import kotlin.random.Random

fun main(){
    val words = arrayOf(
        "кот", "собака", "телефон", "программа", "школа",
        "игра", "машина", "работа", "книга", "яблоко",
        "виселица", "компьютер", "учебник", "окно", "город",
        "река", "день", "ночь", "звезда", "человек",
        "музыка", "учитель", "снег", "лето", "осень",
        "зима", "весна", "солнце", "луна", "дерево"
    )

    var wins = 0
    var losses = 0

    var playAgain = true

    while(playAgain){
        val word = words[Random.nextInt(words.size)]
        val hidden = CharArray(word.length) { '_' }
        val usedLetters = mutableSetOf<Char>()

        var mistakes = 0
        val maxMistakes = hangmanStages.size - 1

        println("\n=== Добро пожаловать в Виселицу! ===")
        println("Счёт: Победы - $wins, Поражения - $losses")
        println("Слово загадано. Длина: ${word.length} букв.")

        while(mistakes < maxMistakes && hidden.contains('_')){
            println("\n" + hangmanStages[mistakes])
            println("Слово: ${hidden.joinToString(" ")}")
            println("Использованные буквы: $usedLetters")
            print("Введите букву: ")

            val input = readLine()?.lowercase()
            if (input.isNullOrEmpty() || input.length != 1) {
                println("❌ ❌ Введите одну букву!❌ ❌ ")
                continue
            }

            val letter = input[0]
            if (!letter.isLetter()) {
                println("❌ ❌ Введите букву, а не другой символ!❌ ❌ ")
                continue
            }

            if (usedLetters.contains(letter)) {
                println("❌ ❌ Вы уже вводили эту букву.❌ ❌ ")
                continue
            }

            usedLetters.add(letter)

            if (word.contains(letter)) {
                println("Есть такая буква! ✅ ✅ ✅ ")
                for (i in word.indices) {
                    if (word[i] == letter) hidden[i] = letter
                }
            } else {
                println("❌ ❌ Такой буквы нет.❌ ❌ ")
                mistakes++
            }
        }

        if (!hidden.contains('_')) {
            wins++
            println("\n🎉 🎉 Победа! Слово было: $word 🎉 🎉 ")
            println("✅ ✅ Вы угадали слово с ${mistakes} ошибками! ✅ ✅ ")
        } else {
            losses++
            println("\n" + hangmanStages[mistakes])
            println("💀💀💀 Вы проиграли! Загаданное слово: $word")
        }

        println("\nОбщий счёт: Победы - $wins, Поражения - $losses")

        print("\nХотите сыграть еще раз? (да/нет): ")
        val answer = readLine()?.lowercase()
        playAgain = answer == "да" || answer == "д" || answer == "yes" || answer == "y"

    }

    println("\nСпасибо за игру! Итоговый счёт: Победы - $wins, Поражения - $losses")
}

val hangmanStages = arrayOf(
    """
  +---+
  |   |
      |
      |
      |
      |
======
""",
    """
  +---+
  |   |
  O   |
      |
      |
      |
======
""",
    """
  +---+
  |   |
  O   |
  |   |
      |
      |
======
""",
    """
  +---+
  |   |
  O   |
 /|   |
      |
      |
======
""",
    """
  +---+
  |   |
  O   |
 /|\  |
      |
      |
======
""",
    """
  +---+
  |   |
  O   |
 /|\  |
 /    |
      |
======
""",
    """
  +---+
  |   |
  O   |
 /|\  |
 / \  |
      |
======
"""
)