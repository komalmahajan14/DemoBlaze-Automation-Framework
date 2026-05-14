Feature: DemoBlaze Homepage Validation

  @sanity
  Scenario: Verify DemoBlaze website launches successfully

    Given User launches browser
    When User navigates to DemoBlaze application through Google search
    Then DemoBlaze homepage should load successfully


  @sanity
  Scenario: Verify welcome greeting displayed on homepage

    Given User launches browser
    When User navigates to DemoBlaze application through Google search
    Then Welcome greeting should be displayed


  @negative
  Scenario: Verify obsolete welcome message is not displayed

    Given User launches browser
    When User navigates to DemoBlaze application through Google search
    Then Obsolete welcome message should not be displayed