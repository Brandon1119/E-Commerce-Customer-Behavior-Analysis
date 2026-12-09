ThisBuild / scalaVersion := "3.3.3"

lazy val root = (project in file("."))
  .settings(
    name := "OOP Assignment 2",
    scalacOptions ++= Seq(
      "-Wunused:all",   // required by the brief: "-Wunused enabled"
      "-deprecation",
      "-feature"
    ),
    libraryDependencies ++= Seq(
      
    )
  )
