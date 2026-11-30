/*
 * Copyright 2025 HM Revenue & Customs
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

package uk.gov.hmrc.ui.pages

import org.openqa.selenium.{By, WebElement}
import uk.gov.hmrc.ui.pages.BasePage

object AtAGlancePage extends BasePage {

  override def pageUrl: String = "http://localhost:20113/paye-expenses-and-benefits/agent"

  def pageUrlNoVendor: String = "http://localhost:20113/paye-expenses-and-benefits/agent"

  override def pageTitle: String =
    "Your PAYE clients - pay-as-you-earn-expenses-benefits-frontend - GOV.UK"

  def selectEmployerPAYEReference(): Unit = {
    driver.findElement(By.id("searchType-2")).click()
  }

  def enterPAYEReference(payeReference: String): Unit = {
    driver.findElement(By.id("searchValue")).sendKeys(payeReference)
  }

  def fileAReturn(): Unit = {
    driver.findElement(By.id("file-a-return")).click()
  }

  def noticeOptions(): Unit = {
    driver.findElement(By.id("notice-options")).click()
  }

  def notificationEmail(): Unit = {
    driver.findElement(By.id("notification-email")).click()
  }

  def clickSearch(): Unit = {
    driver.findElement(By.cssSelector("button.govuk-button--secondary")).click()
  }
}
