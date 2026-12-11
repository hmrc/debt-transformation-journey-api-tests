name := "debt-transformation-journey-api-tests"
version := "0.1"
scalaVersion := "3.3.8"

lazy val root = (project in file("."))
  .settings(
    libraryDependencies ++= Dependencies.compile,
    Test / testOptions := Seq(Tests.Argument(TestFrameworks.ScalaTest, "-h", "target/test-reports/html-report")),
    scalacOptions ++= Seq(
      "-source:3.3",
      "-deprecation",
      "-feature",
      "-Wconf:msg=Flag.*repeatedly:s",
      "-no-indent",
      "-Xfatal-warnings", // disable this while working unless you want a very painful time
      "-Wunused:implicits",
      "-Wunused:imports",
      "-Wunused:locals",
      "-Wunused:params",
      "-Wunused:patvars",
      "-Wunused:privates"
    )
  )

// Note that uk.gov.hmrc.test.api.utils.ScenarioContext is not thread safe
Test / parallelExecution := false
