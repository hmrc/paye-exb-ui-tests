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
    "Change notice options - pay-as-you-earn-expenses-benefits-frontend - GOV.UK"

  // P6 - Employee's tax code

  def selectP6NoChange(): Unit =
    radioButton("input[name='p6'][value='noChange']")

  def selectP6Online(): Unit =
    radioButton("input[name='p6'][value='online']")

  def selectP6ByPost(): Unit =
    radioButton("input[name='p6'][value='byPost']")

  // P6(B) - Employee's amended tax code

  def selectP6BNoChange(): Unit =
    radioButton("input[name='p6B'][value='noChange']")

  def selectP6BOnline(): Unit =
    radioButton("input[name='p6B'][value='online']")

  def selectP6BByPost(): Unit =
    radioButton("input[name='p6B'][value='byPost']")

  // P9 and P9(B) - Tax code for next tax year

  def selectP9NoChange(): Unit =
    radioButton("input[name='p9_p9B'][value='noChange']")

  def selectP9Online(): Unit =
    radioButton("input[name='p9_p9B'][value='online']")

  def selectP9ByPost(): Unit =
    radioButton("input[name='p9_p9B'][value='byPost']")

  // SL1 and SL2 - Student loan notices

  def selectSL1SL2NoChange(): Unit =
    radioButton("input[name='sl1_sl2'][value='noChange']")

  def selectSL1SL2Online(): Unit =
    radioButton("input[name='sl1_sl2'][value='online']")

  def selectSL1SL2ByPost(): Unit =
    radioButton("input[name='sl1_sl2'][value='byPost']")

  // Helper functions

  def btnContinue(): Unit =
    click(By.cssSelector("button.govuk-button[type='submit']"))
}
