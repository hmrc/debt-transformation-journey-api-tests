/*
 * Copyright 2023 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.test.api.scalatest.utils

import org.slf4j.{ Logger, LoggerFactory }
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
