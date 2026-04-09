Feature: Process the APP

  @login
  Scenario Outline: Process the Asset
    When user search for that "<app>"
    Then user clicks in process now button
    Then user fills precapture fields
    Then user clicks on Add Data Button
    Then user click on Select Transformation dropdown
    Then user search for the "<Transformation>"
    Then user selects electron form
    Then user clicks on initiate process now button
    Then user seen the message request initiated successfully
    Examples:
      | app              | Transformation
      | Empolyee_details | ExcelInboundPartition
