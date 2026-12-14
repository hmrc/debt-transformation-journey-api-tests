/*
 * Copyright 2023 HM Revenue & Customs
 *
 */

package uk.gov.hmrc.test.api.scalatest.utils

import org.slf4j.{Logger, LoggerFactory}
import play.api.libs.json.Json
import uk.gov.hmrc.test.api.scalatest.client.WsClient

trait BaseRequests extends BaseUris {

  lazy val logger: Logger = LoggerFactory.getLogger(getClass)

  def createLocalInternalAuthToken(repoResourceTypes: Seq[String], authToken: String = "valid-auth-token"): String = {
    val json =
      Json.obj(
        "token"     -> authToken,
        "principal" -> "object-store",
        "permissions" ->
          repoResourceTypes.map { resourceType =>
            Json.obj(
              "resourceType"     -> resourceType,
              "resourceLocation" -> "*",
              "actions"          -> Json.arr("*")
            )
          }
      )
    val response =
      WsClient.post(s"$internalAuthApiUri/test-only/token", Map("Content-Type" -> "application/json"), json)

    if (response.status != 201)
      throw new RuntimeException("The internal-auth token hasn't been created correctly.")
    else {
      val responseBody = Json.parse(response.body)
      val token = (responseBody \ "token").as[String]
      token
    }
  }
}
