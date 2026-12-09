
# PRG2104 OOP Assignment 2 - E Commerce Customer Behavior Analysis

## GROUP 32

## Team Members & Roles

**Architect:** Olivia Goh Yu En (24109068)

**Responsibilities:**
Designs the case-class model and the high-level pipeline; owns the data-loading code and exception handling; signs every PR for design coherence.


**Coder:** Fong Khai Shiuan (23074925) 

**Responsibilities:**
Owns the three Section-1 question implementations; writes the Scala collection-API code; primary author of the program output.


**Documenter:** Brandon Lee Cheng Yi (23091754) 

**Responsibilities:** 
Write the Section-2 OOP discussion explaining the Scala Collection API; ensuring every commit message references either a log entry or a section ID.


## Project Overview

This project analyse the E-Commerce Customer Behaviour Dataset using the Scala 3 amd Scala Collection API. This covers the customer attributes, spending patterns, membership tiers and satisfaction levels.

## Dataset 4
E-Commerce Customer Behaviour Dataset

## Exception Handling


-If CSV file cannot be found, programs stops and display error message.

-If a row in CSV file have missing data, that row is skipped and warning message is shown, but the other rest data will remain normal.

-If Membership Type or the Satisfaction Level is not recognised, it will give a default value. 


## Analytical Questions
This project investigates the following analytical question:

**How does membership type influence customer purchasing behaviour?**

The analysis consists of three questions:

**Question1:** Top 5 cities ranked by total spending, together with their dominant membership type.

**Question2:** What is the average number of items purchased by each membership type?

**Question3:** Which customers are GOLD members and have a total spend above the overall average?


## Architecture Diagram 
See the'docs/' folder
- Case Class diagram
- Pipeline diagram
- Layered Architecture

## Analytics Implementation

The analytics are implemented in `Analytics.scala` using Scala's immutable Collection API.

### Question 1
- Groups customers by city
- Calculates total spending
- Sorts results in descending order
- Returns the top five cities

### Question 2
- Groups customers by membership type
- Computes the average number of items purchased

### Question 3
- Calculates the overall average spending
- Filters Premium members
- Returns customers whose spending exceeds the overall average
