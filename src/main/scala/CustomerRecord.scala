enum MembershipType:
  case Gold, Silver, Bronze

enum SatisfactionLevel:
  case Satisfied, Neutral, Unsatisfied, Unknown // Unknown covers blank cells in the CSV

case class CustomerRecord(
                           customerID: Int,
                           gender: String,
                           age: Int,
                           city: String,
                           membershipType: MembershipType,
                           totalSpend: Double,
                           itemsPurchased: Int,
                           averageRating: Double,
                           discountApplied: Boolean,
                           daysSinceLastPurchase: Int,
                           satisfactionLevel: SatisfactionLevel
                         )
