object OutputFormatter:

  def printQuestion(title: String): Unit =
    println()
    println("=" * 60)
    println(title)
    println("=" * 60)

  def printLine(): Unit =
    println("-" * 60)
