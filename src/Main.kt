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
    }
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