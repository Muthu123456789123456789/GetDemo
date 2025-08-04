package resources;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import pojo.AddPlace;
import pojo.Location;

public class TestDataBuild {

	
	public AddPlace addPayload(String name, String language, String address, String phone, String website) {
        AddPlace p = new AddPlace();
        p.setAccuracy(0);
        p.setName(name);
        p.setPhone_number(phone);
        p.setAddress(address);
        p.setWebsite(website);
        p.setLanguage(language);

        Location l = new Location();
        l.setLat(33.427362);
        l.setLng(-38.383494);
        p.setLocation(l);

        List<String> types = Arrays.asList("shoe park", "shop");
        p.setTypes(types);

        return p;
    }
	public String deletePlacePayload(String place_id) {
	    return "{ \"place_id\": \"" + place_id + "\" }";
	}


}
