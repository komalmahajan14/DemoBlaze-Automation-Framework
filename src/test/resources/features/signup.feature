Feature: DemoBlaze Signup Validation

  @sanity
  Scenario: Verify user signup successfully

    Given User launches browser
    When User navigates to DemoBlaze application through Google search
    And User clicks on signup button
    Then Signup username and password fields should be visible and editable
    And User enters dynamic signup credentials
    And User clicks signup submit button
    Then Signup success popup should be displayed
    And User accepts signup popup


  @negative
  Scenario: Verify already existing user signup validation

    Given User launches browser
    When User navigates to DemoBlaze application through Google search
    And User clicks on signup button
    And User enters existing signup credentials
    And User clicks signup submit button
    Then Existing user popup should be displayed
    And User accepts signup popup

  @sanity
  Scenario Outline: Verify valid username entry in signup form

    Given User launches browser
    When User navigates to DemoBlaze application through Google search
    And User clicks on signup button
    Then Signup username and password fields should be visible and editable
    When User enters valid username "<username>"
    Then Username "<username>" should be entered successfully

  Examples:
    | username         |
    | testuser123      |
    | demoblazeuser01  |