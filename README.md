# debt-transformation-journey-api-tests

## Running the tests

Plugins used in the repo

![plugins.png](images/plugins.png)

Prior to executing the tests ensure you have:
 - Installed [MongoDB](https://docs.mongodb.com/manual/installation/) 
 - Installed/configured [service manager](https://github.com/hmrc/service-manager)

### To run the scalaTests

1. Right click on the `src/test/scala/uk/gov/hmrc/test/api/scalatest` package
2. Select "Run ScalaTest in 'scala'...

will run the scalaTests in the runner

Other ways to run scala test:

Go to `src/test/scala/uk/gov/hmrc/test/api/scalatest/specs`
1. Open each `*Spec.scala` file
2. Click on the Runner Icon which is present on Class level or Feature level or Scenario Level

Then execute the `*_tests.sh` script:

To run all time to pay eligibility acceptance test run the below `.sh` script

`run_time_to_pay_eligibility_api_acceptance_tests.sh`

The tests default to the `local` environment.  For a complete list of supported param values, see:
 - `src/test/resources/application.conf` for **environment** 

### Scalafmt
This repository uses [Scalafmt](https://scalameta.org/scalafmt/), a code formatter for Scala. The formatting rules configured for this repository are defined within [.scalafmt.conf](.scalafmt.conf).

To apply formatting to this repository using the configured rules in [.scalafmt.conf](.scalafmt.conf) execute:

 ```
 sbt scalafmtAll scalafmtSbt
 ```

To check files have been formatted as expected execute:

 ```
 sbt scalafmtCheckAll scalafmtSbtCheck
 ```