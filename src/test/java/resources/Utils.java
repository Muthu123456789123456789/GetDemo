package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {

public static	 RequestSpecification req;
	
	  public RequestSpecification requestSpecification() throws IOException 
	  
	  
	  {
if(req==null)
{
		  PrintStream log = new PrintStream(new FileOutputStream("Logging.txt"));

		     req = new RequestSpecBuilder()
		            .setBaseUri(getGlobalValue("baseUrl"))
		            .addQueryParam("key", "qaclick123")
		            .addFilter(RequestLoggingFilter.logRequestTo(log))
		            .addFilter(ResponseLoggingFilter.logResponseTo(log))
		            .setContentType(ContentType.JSON)
		            .build();

		    return req;
}
return req;

	  }
	  
	public static String getGlobalValue(String Key) throws IOException {
	
		Properties prop = new Properties();
		
		FileInputStream fileInputStream = new FileInputStream("C:\\Users\\NEELA\\Downloads\\BDDRestAssured\\BDDRestAssured\\src\\test\\java\\resources\\global.properties");

		prop.load(fileInputStream);
		
		return	prop.getProperty(Key);
		
	
	}
	public String getJsonpath(Response response, String key) {
	    if (response == null) {
	        throw new IllegalStateException("Response is null. Ensure the API call happened before extracting JSON.");
	    }

	    String responseString = response.asString();

	    if (responseString == null || responseString.trim().isEmpty()) {
	        throw new IllegalArgumentException("Response body is empty! Cannot extract JSON path.");
	    }

	    JsonPath js = new JsonPath(responseString);
	    return js.get(key).toString();
	}

	

}
