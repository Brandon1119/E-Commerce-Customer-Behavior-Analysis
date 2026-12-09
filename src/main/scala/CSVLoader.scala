import scala.io.Source
import scala.util.{Try, Success, Failure, Using}

object CSVLoader:

  private def parseMembership(raw: String): Either[String, MembershipType] =
    raw.trim match
      case "Gold" => Right(MembershipType.Gold)
      case "Silver" => Right(MembershipType.Silver)
      case "Bronze" => Right(MembershipType.Bronze)
      case other => Left(s"unknown membership type '$other'")

  private def parseSatisfaction(raw: String): Either[String, SatisfactionLevel] =
    raw.trim match
      case "Satisfied" => Right(SatisfactionLevel.Satisfied)
      case "Neutral" => Right(SatisfactionLevel.Neutral)
      case "Unsatisfied" => Right(SatisfactionLevel.Unsatisfied)
      case "" => Right(SatisfactionLevel.Unknown) // 2 rows in the dataset have this blank
      case other => Left(s"unknown satisfaction level '$other'")
      
  // Parses ONE line into a CustomerRecord, wrapped in Try so a bad row
  // doesn't crash the whole program -- caller decides what to do with failures.
  private def parseLine(line: String): Either[String, CustomerRecord] =
    val cols = line.split(",", -1).map(_.trim) // -1 keeps trailing empty fields
    for
      customerID <- cols(0).toIntOption.toRight(s"invalid customerID '${cols(0)}'")
      age <- cols(2).toIntOption.toRight(s"invalid age '${cols(2)}'")
      membershipType <- parseMembership(cols(4))
      totalSpend <- cols(5).toDoubleOption.toRight(s"invalid totalSpend '${cols(5)}'")
      itemsPurchased <- cols(6).toIntOption.toRight(s"invalid itemsPurchased '${cols(6)}'")
      averageRating <- cols(7).toDoubleOption.toRight(s"invalid averageRating '${cols(7)}'")
      daysSinceLastPurchase <- cols(9).toIntOption.toRight(s"invalid daysSinceLastPurchase '${cols(9)}'")
      satisfactionLevel <- parseSatisfaction(cols(10))
    yield CustomerRecord(
      customerID = customerID,
      gender = cols(1),
      age = age,
      city = cols(3),
      membershipType = membershipType,
      totalSpend = totalSpend,
      itemsPurchased = itemsPurchased,
      averageRating = averageRating,
      discountApplied = cols(8).equalsIgnoreCase("TRUE"),
      daysSinceLastPurchase = daysSinceLastPurchase,
      satisfactionLevel = satisfactionLevel
    )

  def load(path: String): Either[String, List[CustomerRecord]] =
    Try(Source.fromResource(path)) match
      case Failure(err) =>
        Left(s"Could not load '$path' as a classpath resource. " +
          s"Check it exists at src/main/resources/$path (case-sensitive). Cause: ${err.getMessage}")

      case Success(source) =>
        Using(source) { src =>
          val lines = src.getLines().toList.drop(1) // drop header
          val parsed = lines.zipWithIndex.map { case (line, idx) =>
            parseLine(line).left.map(msg => s"line ${idx + 2}: $msg")
          }
          val (failures, records) = parsed.partitionMap(identity)
          failures.foreach(f => System.err.println(s"[skipped] $f"))
          (records, lines.size)
        } match
          case Success((records, totalLines)) if records.nonEmpty => Right(records)
          case Success((_, totalLines)) =>
            Left(s"Found $totalLines data lines in '$path' but ALL of them failed to parse.")
          case Failure(err) =>
            Left(s"IO error while reading '$path': ${err.getMessage}")
