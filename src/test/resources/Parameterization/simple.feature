Feature:This feature explains cucumber parameterization
@Smoke
Scenario:
Passing simple parameter to a step
Given i have 5 and 6
When i add them
Then print the result
@smoke
Scenario: 
Passing string as argument

Given I have "apple and apple"
Then print the fruit name

@smoke
Scenario:
Passing list of fruits as argument
Given I have following fruits:
|apple|
|banana|
|guava|
|kiwi|
|strawberry|
|mango|
|orange|
Then display the list



@smoke
Scenario:
Passing table to the step
Given I have following fruit data:
|apple|10|green|
|banana|6|red|
|strawberry|20|red|
|pineapple|1|yellow|
|mango|12|yellow|

Then print the fruit data

@smoke
Scenario: 
Passing data table from excel:
Given I have following fruit data from excel
Then print the fruit data
@smoke
Scenario Outline:
Given I have "<fruit>" and its <quantity> 
Then print single fruit info

Examples:
  |fruit|quantity|
  |apple|10|
  |banana|20|
  |strawberry|12|
  
  @smoke
  Scenario Outline:
  Accept data from excel sheet
  
  Given Read data from row <rownum> from excel
  Then print single fruit info
  
  Examples:
  |rownum|
  |1|
  |2|
  |3|
  |4|
  |5|
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  
  