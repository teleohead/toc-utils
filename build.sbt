ThisBuild / scalaVersion := "3.3.1"
ThisBuild / organization := "org.yubing"
ThisBuild / version      := "0.1.0"

lazy val core = project.in(file("core"))
  .settings(name := "toc-core")

lazy val booleanAlgebra = project.in(file("boolean-algebra"))
  .dependsOn(core)
  .settings(name := "toc-boolean-algebra")

lazy val automata = project.in(file("automata"))
  .settings(name := "toc-automata")

lazy val tm = project.in(file("tm"))
  .settings(name := "toc-tm")

// Aggregate (sbt compile / test hits everything)

lazy val root = project.in(file("."))
  .aggregate(core, booleanAlgebra, automata, tm)
  .settings(name := "toc-utils")