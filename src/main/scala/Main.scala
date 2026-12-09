@main def run(): Unit =
  CSVLoader.load("E-commerce.csv") match
    case Left(error) =>
      println(s"Error: $error")

    case Right(customers) =>
      println(s"Loaded ${customers.size} valid customer records.")

      OutputFormatter.printQuestion("Q1: Top 5 cities by total customer spend")
      Analysis.topCitiesBySpend(customers).foreach { row =>
        println(f"#${row.rank} ${row.city}%-15s (${row.membershipType}) -> total spend: $$${row.totalSpend}%.2f")
      }

      OutputFormatter.printQuestion("Q2: Average items purchased, by membership type")
      Analysis.averageItemsPerTier(customers).toSeq
        .sortBy(-_._2)
        .foreach { case (tier, avgItems) => println(f"$tier%-8s -> avg items: $avgItems%.2f") }

      OutputFormatter.printQuestion("Q3: Gold members spending above the overall average")
      val overallAvg: Double =
        if customers.nonEmpty then customers.map(_.totalSpend).sum / customers.size
        else 0.0
      println(f"(Overall average spend: $$${overallAvg}%.2f)")
      val premiumSpenders = Analysis.premiumAboveAverageSpenders(customers)
      println(f"Found ${premiumSpenders.size} matching customers.")
      val previewSize = 10
      println(f"Showing top $previewSize by spend:")
      premiumSpenders.take(previewSize).foreach { case (id, spend) =>
        println(f"  Customer #$id -> $$${spend}%.2f")
      }
