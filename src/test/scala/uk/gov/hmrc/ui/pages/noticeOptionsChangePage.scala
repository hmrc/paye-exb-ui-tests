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

import org.openqa.selenium.interactions.Actions
import org.openqa.selenium.{By, WebElement}
import uk.gov.hmrc.ui.pages.BasePage

object noticeOptionsChangePage extends BasePage {

  override def pageUrl: String = "http://localhost:20113/paye-expenses-and-benefits/agent/notice-options/change"

  def pageUrlNoVendor: String = "http://localhost:20113/paye-expenses-and-benefits/agent/notice-options/change"

  override def pageTitle: String =
    "Ag5 - pay-as-you-earn-expenses-benefits-frontend - GOV.UK"

  // P6 - Employee's tax code

  def selectP6NoChange(): Unit =
    radioButton("input[name='value1'][value='option1']")

  def selectP6Online(): Unit =
    radioButton("input[name='value1'][value='option2']")

  def selectP6ByPost(): Unit =
    radioButton("input[name='value1'][value='option3']")

  // P6(B) - Employee's amended tax code

  def selectP6BNoChange(): Unit =
    radioButton("input[name='value2'][value='option1']")

  def selectP6BOnline(): Unit =
    radioButton("input[name='value2'][value='option2']")

  def selectP6BByPost(): Unit =
    radioButton("input[name='value2'][value='option3']")

  // P9 and P9(B) - Tax code for next tax year

  def selectP9NoChange(): Unit =
    radioButton("input[name='value3'][value='option1']")

  def selectP9Online(): Unit =
    radioButton("input[name='value3'][value='option2']")

  def selectP9ByPost(): Unit =
    radioButton("input[name='value3'][value='option3']")

  // SL1 and SL2 - Student loan notices

  def selectSL1SL2NoChange(): Unit =
    radioButton("input[name='value4'][value='option1']")

  def selectSL1SL2Online(): Unit =
    radioButton("input[name='value4'][value='option2']")

  def selectSL1SL2ByPost(): Unit =
    radioButton("input[name='value4'][value='option3']")

  // Helper functions

  def btnContinue(): Unit =
    click(By.cssSelector("button.govuk-button[type='submit']"))
}
