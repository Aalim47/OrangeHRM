Feature:this feature tests all the functionalities of PIM Menu
Scenario:
Verify if employee name appears while creating an user
When user opens PIM Menu
And adds user with name Divya nadaf
And save the details
Then verify if the user is created with same name in Admin menu
 