/*
 * Copyright 2023 HM Revenue & Customs
 *
 */

package uk.gov.hmrc.test.api.scalatest.utils

import uk.gov.hmrc.test.api.scalatest.conf.TestConfiguration

trait BaseUris {
  val internalAuthApiUri: String =
    TestConfiguration.url("internal-auth")
}
