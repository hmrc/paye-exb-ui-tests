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

package uk.gov.hmrc.ui.specs

import org.openqa.selenium.By
import org.scalatest.featurespec.AnyFeatureSpec
import org.scalatest.verbs.ShouldVerb
import org.scalatest.{BeforeAndAfterAll, BeforeAndAfterEach, GivenWhenThen}
import uk.gov.hmrc.selenium.webdriver.{Browser, ScreenshotOnFailure}
import uk.gov.hmrc.ui.pages.*
import uk.gov.hmrc.ui.util.Users.LoginTypes.HASDIRECT
import uk.gov.hmrc.ui.util.Users.UserTypes.{Agent, Individual, Organisation}
import uk.gov.hmrc.ui.tags.*
import uk.gov.hmrc.selenium.webdriver.Driver.instance

class e2eSpec
    extends AnyFeatureSpec
    with BaseSpec
    with GivenWhenThen
    with ShouldVerb
    with BeforeAndAfterAll
    with BeforeAndAfterEach
    with Browser
    with ScreenshotOnFailure {

  Feature("paye-expenses-and-benefits End to End Journeys") {
    /*
    Scenario(
      "Login into PAYE-EXB as Agent",
      e2eJourney
    ) {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(HASDIRECT, Agent)

      Then("the PAYE-EXB page is shown")
      HomePage.verifyPageTitle(HomePage.pageTitle)
    }

    Scenario(
      "Login into PAYE-EXB as an Org",
      e2eJourney
    ) {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(HASDIRECT, Organisation)

      Then("the PAYE-EXB page is shown")
      HomePage.verifyPageTitle(HomePage.pageTitle)
    }
     */

    Scenario(
      "Login into PAYE-EXB as an Agent submit using PAYE reference",
      e2eJourney
    ) {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(HASDIRECT, Agent)

      And("the At A Glance page is shown")
      AtAGlancePage.verifyPageTitle(AtAGlancePage.pageTitle)

      When("the user searches using an employer PAYE reference")
      AtAGlancePage.selectEmployerPAYEReference()
      AtAGlancePage.enterPAYEReference("754/KG12677")
      AtAGlancePage.clickSearch()

      Then("the client page is shown after submitting PAYE reference")
      ClientPage.verifyPageTitle(ClientPage.pageTitle)
    }

    Scenario(
      "Login into PAYE-EXB as an Agent and try to file a return for a client you are unauthorised for",
      e2eJourney
    ) {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(HASDIRECT, Agent)

      And("the At A Glance page is shown")
      AtAGlancePage.verifyPageTitle(AtAGlancePage.pageTitle)

      Then("the user navigates to file a return and the page is shown")
      AtAGlancePage.fileAReturn()
      filingChoicesPage.verifyPageTitle(filingChoicesPage.pageTitle)
    }

    Scenario(
      "Login into PAYE-EXB as an Agent and try to change notice options and check answers",
      e2eJourney
    ) {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(HASDIRECT, Agent)

      And("the At A Glance page is shown")
      AtAGlancePage.verifyPageTitle(AtAGlancePage.pageTitle)

      And("the user navigates to change notice options and the page is shown")
      AtAGlancePage.noticeOptions()
      noticeOptionsPage.verifyPageTitle(noticeOptionsPage.pageTitle)

      And("the user confirms they want to change notice options to all clients and clicks continue")
      noticeOptionsPage.selectApplyChangesToAllClients()
      noticeOptionsPage.btnContinue()

      Then("the notice options change page is shown and an option is selected and submit is clicked")
      noticeOptionsChangePage.verifyPageTitle(noticeOptionsChangePage.pageTitle)
      noticeOptionsChangePage.selectP6BByPost()
      noticeOptionsChangePage.selectP6Online()
      noticeOptionsChangePage.selectP9ByPost()
      noticeOptionsChangePage.selectSL1SL2NoChange()
      noticeOptionsChangePage.btnContinue()

      And("the user checks and confirms the options selected")
      noticeOptionsCheckAnswersPage.verifyPageTitle(noticeOptionsCheckAnswersPage.pageTitle)
      noticeOptionsCheckAnswersPage.checkClientAnswers()
      noticeOptionsChangePage.selectP6BOnline()
      noticeOptionsChangePage.btnContinue()
      noticeOptionsCheckAnswersPage.btnConfirmChange()
    }

    Scenario(
      "Login into PAYE-EXB as an Agent and try to add an email for notifications",
      e2eJourney
    ) {

      Given("the user is logged in through the AuthWizard page")
      AuthWizard.login(HASDIRECT, Agent)

      And("the At A Glance page is shown")
      AtAGlancePage.verifyPageTitle(AtAGlancePage.pageTitle)

      Then("the user navigates to add my email and the page is shown")
      AtAGlancePage.notificationEmail()
      notificationEmailPage.verifyPageTitle(notificationEmailPage.pageTitle)
    }
  }
}
