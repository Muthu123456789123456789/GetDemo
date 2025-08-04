package stepdefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddPlace;
import pojo.Location;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;


public class StepDefination extends Utils{
	
	RequestSpecification res;
    ResponseSpecification responseSpecBuilder;
    Response response;
   static String  place_id;
    TestDataBuild data = new TestDataBuild();
  //  JsonPath jsonPath1;
   

    @Given("Add Place Payload {string} {string} {string} {string} {string}")
    public void add_place_payload(String name, String language, String address, String phonenumber, String website) throws IOException {
        responseSpecBuilder = new ResponseSpecBuilder()
                .expectStatusCode(200)
                .expectContentType(ContentType.JSON)
                .build();

        res = given().relaxedHTTPSValidation()
                .log().all()
                .spec(requestSpecification())
                .body(data.addPayload(name, language, address, phonenumber, website));
    }

    @When("user calls {string} with {string} http request")
    public void user_calls_with_post_http_request(String resources, String method) {
        APIResources resourceAPI = APIResources.valueOf(resources);
        System.out.println("Resource Path: " + resourceAPI.getResource());

        if (res == null) {
            throw new IllegalStateException("Request specification 'res' is null. Ensure @Given step was executed.");
        }

        if (method.equalsIgnoreCase("POST")) {
            response = res.when().post(resourceAPI.getResource());
        } else if (method.equalsIgnoreCase("GET")) {
            response = res.when().get(resourceAPI.getResource());
        }

        System.out.println("Calling API: " + resourceAPI.getResource() + " with method: " + method);
        System.out.println("Response: " + response);
        if (response != null) {
            System.out.println("Response Body: " + response.asString());
        }
    }

    


    @Then("the API call is success with the status code {int}")
    public void the_api_call_is_success_with_the_status_code(Integer int1) {
		org.junit.Assert.assertEquals( response.statusCode(), 200);
	   
	}
    @Then("{string} in response body is {string}")
    public void in_response_body_is_ok(String key, String expectedValue) {
      //  Assert.assertNotNull("Response is null. Ensure API call happened before this step.", response);

        String responseString = response.asString();
        System.out.println("Response Body: " + responseString);

        JsonPath jsonPath = new JsonPath(responseString);
        String actualValue = jsonPath.getString(key);
        Assert.assertEquals(expectedValue, actualValue);
    }

    

	
	@Then("{string} in reponse body is {string}")
	public void in_reponse_body_is(String Scope, String App) {
		
		String asString1 = response.asString();
		   
		   JsonPath jsg= new JsonPath(asString1);
		   
		   
		   
		   org.junit.Assert.assertEquals(jsg.getString(Scope), App);
		
		
	   
	}

	@Then("Verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resourcename) throws IOException {
		
		//request Spec
		place_id = getJsonpath(response,"place_id");
		res = given().relaxedHTTPSValidation()
                .log().all().spec(requestSpecification()).queryParam("place_id", place_id);
		
	user_calls_with_post_http_request(resourcename,"Get");
	
	String actualName = getJsonpath(response,"name");
	Assert.assertEquals(actualName, expectedName);
	}
	
	
	
	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {
	    res = given()
	        .log().all()
	        .spec(requestSpecification())
	        .body(data.deletePlacePayload(place_id));
	    
	    System.out.println("place_id in DeletePlace Payload: " + place_id);
	}

	@When("user calls {string} with  {string} http request")
	public void user_calls_with_http_request(String string, String string2) {
	 

	}
	@Then("the API call got success with the status code {int}")
	public void the_api_call_got_success_with_the_status_code(Integer int1) {
	   
	}

}
