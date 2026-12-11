import sbt.*

object Dependencies {

  val compile = Seq[ModuleID](
    "org.scalatest"              %% "scalatest"       % "3.2.20" % Test,
    "com.typesafe.scala-logging" %% "scala-logging"   % "3.9.6"  % Test,
    "org.apache.pekko"           %% "pekko-http"      % "1.4.0"  % Test,
    "uk.gov.hmrc"                %% "api-test-runner" % "0.10.0" % Test
  )
}
