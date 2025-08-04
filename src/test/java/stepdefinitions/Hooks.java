package stepdefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {
	
	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		
		StepDefination a = new StepDefination();
		
		if (a.place_id==null) {
			
		
		a.add_place_payload("Muthu", "Tamil", "Sholinganallur", "33434334", "http://google.com");
		
		a.user_calls_with_http_request("AddPlaceAPI", "Post");
		
		a.verify_place_id_created_maps_to_using("Muthu", "Post");

	}

	}}
