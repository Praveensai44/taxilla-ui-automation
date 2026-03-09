Feature: Application Login

  Scenario Outline: Login to Taxilla with valid Credentials
    Given : user launches the application
    Then user enters valid "<UserName>" and "<Password>"
    Then user click on submit button.
    Then user enters "<SecQ1>" and "<SecQ2>"
    Then user click on login button
    Then user navigated to application home page and seen "<OrgName>"
    Examples:
      | UserName    | Password    | SecQ1 | SecQ2 | OrgName |
      | etltest     | Test@123456 | test  | test  | ETL     |