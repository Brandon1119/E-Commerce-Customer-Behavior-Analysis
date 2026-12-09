case class CityRanking(rank: Int, city: String, membershipType: MembershipType, totalSpend: Double)

object Analysis:

  /** Q1 (Top-N): the top 5 cities ranked by total customer spend, each
   * tagged with its dominant membership tier.
   * Chain: groupBy -> map(sum) -> toList -> sortBy -> take -> zipWithIndex -> map. */
  def topCitiesBySpend(customers: List[CustomerRecord], n: Int = 5): List[CityRanking] =
    customers
      .groupBy(_.city)                    // Map[String, List[CustomerRecord]]
      .map { case (city, group) =>
        val totalSpend = group.map(_.totalSpend).sum
        val dominantTier = group.groupBy(_.membershipType).maxBy(_._2.size)._1
        (city, dominantTier, totalSpend)
      }
      .toList
      .sortBy(-_._3)                      // descending by total spend
      .take(n)
      .zipWithIndex
      .map { case ((city, tier, spend), idx) => CityRanking(idx + 1, city, tier, spend) }

  /** Q2 (Aggregation by group): average items purchased, per membership type. */
  def averageItemsPerTier(customers: List[CustomerRecord]): Map[MembershipType, Double] =
    customers
      .groupBy(_.membershipType)
      .map { case (tier, group) =>
        val totalItems = group.map(_.itemsPurchased).sum
        // Option-based guard against a division by zero if a tier were ever empty.
        val maybeAverage: Option[Double] =
          if group.nonEmpty then Some(totalItems.toDouble / group.size) else None
        tier -> maybeAverage.getOrElse(0.0)
      }

  /** Q3 (Filter + relational pipeline): Gold members whose total spend is
   * above the overall average. Chain: filter -> map -> sortBy (3+ ops),
   * predicate combines two conditions on different attributes with &&.
   */
  def premiumAboveAverageSpenders(customers: List[CustomerRecord]): List[(Int, Double)] =
    val overallAverage: Double =
      if customers.nonEmpty then customers.map(_.totalSpend).sum / customers.size
      else 0.0

    customers
      .filter(c => c.membershipType == MembershipType.Gold && c.totalSpend > overallAverage)
      .map(c => (c.customerID, c.totalSpend))
      .sortBy(-_._2) // descending by spend
