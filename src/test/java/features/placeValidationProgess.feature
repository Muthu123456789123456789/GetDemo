Feature: Validating Place API's

@AddPlace
Scenario Outline: Verify if place is being succesfully added using AddPlaceAPI
     Given Add Place Payload "<name>" "<language>" "<address>" "<phonenumber >" "<website>" 
     
     When user calls "AddPlaceAPI" with "Post" http request
     
     Then the API call is success with the status code 200
     
     And "status" in response body is "OK"

     And "scope" in reponse body is "APP"
     
     And Verify place_Id created maps to "<name>" using "getPlaceAPI"     
     Examples: 
     
     |name            | language|             address      |phonenumber       |website           |
     |Muthu Raja House|Tamil    |29, side layout, cohen 09 |(+91) 983 893 3937 |http://google.com |
   #  |Neela House     |English   |Sholinganallur            |(+91) 232 2332 8383|http://Amazon.com |
   
   @DeletePlace
   Scenario: Verify the Delete place functionality is working
   
   Given DeletePlace Payload
   
   When user calls "deletePlaceAPI" with  "Post" http request
   
   Then the API call got success with the status code 200
   
  # And "status" in response body is "Ok"